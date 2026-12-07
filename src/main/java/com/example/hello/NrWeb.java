package com.example.hello;

import com.newrelic.api.agent.ExtendedRequest;
import com.newrelic.api.agent.HeaderType;
import com.newrelic.api.agent.NewRelic;
import com.newrelic.api.agent.Response;
import com.sun.net.httpserver.HttpExchange;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

/**
 * Tells New Relic that a JDK HttpServer request is a WEB transaction, with its URL and HTTP
 * status. New Relic does not instrument the JDK HttpServer on its own, so without this the
 * requests show up as "Non-web" and the APM web metrics (response time, Apdex, errors) stay empty.
 * Without the agent attached, every call here is a no-op.
 */
final class NrWeb {

    private NrWeb() {
    }

    static void start(HttpExchange exchange) {
        NewRelic.getAgent().getTransaction().setWebRequest(new Req(exchange));
    }

    static void finish(int status) {
        NewRelic.getAgent().getTransaction().setWebResponse(new Resp(status));
    }

    private static final class Req extends ExtendedRequest {
        private final HttpExchange ex;

        Req(HttpExchange ex) {
            this.ex = ex;
        }

        @Override public String getMethod() { return ex.getRequestMethod(); }
        @Override public String getRequestURI() { return ex.getRequestURI().getPath(); }
        @Override public String getRemoteUser() { return null; }
        @Override public Enumeration<?> getParameterNames() { return Collections.emptyEnumeration(); }
        @Override public String[] getParameterValues(String name) { return null; }
        @Override public Object getAttribute(String name) { return null; }
        @Override public String getCookieValue(String name) { return null; }
        @Override public HeaderType getHeaderType() { return HeaderType.HTTP; }
        @Override public String getHeader(String name) { return ex.getRequestHeaders().getFirst(name); }
        @Override public List<String> getHeaders(String name) { return ex.getRequestHeaders().get(name); }
    }

    private static final class Resp implements Response {
        private final int status;

        Resp(int status) {
            this.status = status;
        }

        @Override public int getStatus() { return status; }
        @Override public String getStatusMessage() { return status >= 500 ? "Internal Server Error" : "OK"; }
        @Override public String getContentType() { return "text/html"; }
        @Override public HeaderType getHeaderType() { return HeaderType.HTTP; }
        @Override public void setHeader(String name, String value) { }
    }
}
