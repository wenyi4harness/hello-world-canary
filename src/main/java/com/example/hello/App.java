package com.example.hello;

import com.newrelic.api.agent.NewRelic;
import com.newrelic.api.agent.Trace;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

/**
 * Minimal CI/CD demo app.
 *
 * Default: runs a tiny web server (JDK built-in, no dependencies) on PORT (default 80).
 * GET / returns the greeting, the thank-you line, the app version and the container
 * host name, so you can see which version and which task answered each request.
 *
 * RUN_ONCE=true: prints the same lines to the console and exits (used by build.sh in CI).
 */
public final class App {

    private App() {
    }

    public static void main(String[] args) throws IOException {
        printBanner();
        if ("true".equalsIgnoreCase(System.getenv("RUN_ONCE"))) {
            System.out.println(Greeter.hello(resolveUser(args)));
            System.out.println(Greeter.THANK_YOU);
            System.out.println("App version: " + version());
            return;
        }

        int port = Integer.parseInt(envOr("PORT", "80"));
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", App::handle);
        server.start();
        System.out.println("hello-world-canary " + version() + " listening on port " + port);
    }

    /**
     * dispatcher = true makes each request a New Relic web transaction (the JDK HttpServer is
     * not auto-instrumented). Without the agent attached, these calls are no-ops.
     */
    @Trace(dispatcher = true)
    private static void handle(HttpExchange exchange) throws IOException {
        NrWeb.start(exchange);
        NewRelic.setTransactionName("Web", "/hello");
        NewRelic.addCustomParameter("deployId", deployId());
        NewRelic.addCustomParameter("appVersion", version());
        String name = queryParam(exchange.getRequestURI().getRawQuery(), "name");
        if (name == null) {
            name = envOr("HELLO_USER", "friend");
        }
        String userAgent = exchange.getRequestHeaders().getFirst("User-Agent");
        boolean fail = FaultSwitch.shouldFail(FaultSwitch.rate(), userAgent, Math.random());
        String body = fail
                ? "<!doctype html><h1>500: simulated bad release</h1><p>Version " + Page.escape(version()) + "</p>"
                : Page.render(name, version(), hostName(), deployId());
        if (fail) {
            NewRelic.noticeError("HTTP 500: simulated bad release " + version());
        }
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
        exchange.getResponseHeaders().set("X-App-Version", version());
        exchange.getResponseHeaders().set("X-Deploy-Id", deployId());
        NrWeb.finish(fail ? 500 : 200);
        exchange.sendResponseHeaders(fail ? 500 : 200, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }

    static String resolveUser(String[] args) {
        if (args != null && args.length > 0 && !args[0].isBlank()) {
            return args[0];
        }
        String fromEnv = System.getenv("HELLO_USER");
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv;
        }
        return System.getProperty("user.name");
    }

    /** Unique per pipeline run (set by the pipeline), so a re-deploy of the same code is still identifiable. */
    static String deployId() {
        return envOr("DEPLOY_ID", "local");
    }

    static String version() {
        String v = App.class.getPackage().getImplementationVersion();
        return v == null ? "dev" : v;
    }

    static String queryParam(String rawQuery, String key) {
        if (rawQuery == null) {
            return null;
        }
        for (String pair : rawQuery.split("&")) {
            int i = pair.indexOf('=');
            if (i > 0 && pair.substring(0, i).equals(key)) {
                String value = URLDecoder.decode(pair.substring(i + 1), StandardCharsets.UTF_8);
                return value.isBlank() ? null : value;
            }
        }
        return null;
    }

    static String envOr(String key, String fallback) {
        String v = System.getenv(key);
        return (v == null || v.isBlank()) ? fallback : v;
    }

    private static String hostName() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (IOException e) {
            return "unknown";
        }
    }

    /** Prints banner.txt from the jar. Replace that file to change the banner. */
    private static void printBanner() {
        try (InputStream in = App.class.getResourceAsStream("/banner.txt")) {
            if (in == null) {
                return;
            }
            try (BufferedReader reader =
                         new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                System.out.println(reader.lines().collect(Collectors.joining(System.lineSeparator())));
            }
        } catch (IOException e) {
            // A missing banner must never break the build.
        }
    }
}
