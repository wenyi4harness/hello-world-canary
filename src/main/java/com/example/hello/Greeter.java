package com.example.hello;

public final class Greeter {
    public static final String THANK_YOU =
            "Behind every student success story is a teacher who cares. "
                    + "Thank you for making a difference.";

    private Greeter() {
    }

    public static String hello(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, friend!";
        }
        return "Hello, " + name.trim() + "!";
    }
}
