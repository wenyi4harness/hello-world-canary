package com.example.hello;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Minimal CI demo app.
 *
 * Username comes from, in order: first command-line argument, the HELLO_USER
 * environment variable, then the operating-system user name.
 */
public final class App {

    private App() {
    }

    public static void main(String[] args) {
        printBanner();
        System.out.println(Greeter.hello(resolveUser(args)));
        System.out.println(Greeter.THANK_YOU);
        System.out.println("App version: " + version());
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

    static String version() {
        String v = App.class.getPackage().getImplementationVersion();
        return v == null ? "dev" : v;
    }

    /** Prints banner.txt from the jar. Replace that file to change the banner. */
    private static void printBanner() {
        try (InputStream in = App.class.getResourceAsStream("/banner.txt")) {
            if (in == null) {
                return;
            }
            try (BufferedReader reader =
                         new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            // A missing banner must never break the build.
        }
    }
}
