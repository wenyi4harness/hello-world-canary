package com.example.hello;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/** Renders the landing page from src/main/resources/index.html. Edit that file to change the copy or design. */
final class Page {

    private static String template;

    private Page() {
    }

    static String render(String name, String version, String host, String deployId) {
        if (template == null) {
            template = readResource("/index.html");
        }
        String n = (name == null || name.isBlank()) ? "friend" : name.trim();
        return template
                .replace("{{NAME}}", escape(n))
                .replace("{{VERSION}}", escape(version))
                .replace("{{HOST}}", escape(host))
                .replace("{{DEPLOY}}", escape(deployId));
    }

    static String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    private static String readResource(String path) {
        try (InputStream in = Page.class.getResourceAsStream(path)) {
            if (in == null) {
                return "<h1>Hello, {{NAME}}!</h1><p>Version {{VERSION}}</p>";
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            return "<h1>Hello, {{NAME}}!</h1><p>Version {{VERSION}}</p>";
        }
    }
}
