package com.example.hello;

/** Builds the greeting lines. Kept separate from App so it is easy to unit test. */
public final class Greeter {

    public static final String THANK_YOU =
            "Behind every student success story, there's one great team making it possible. "
                    + "Thank you for making a difference.";

    private Greeter() {
    }

    public static String hello(String username) {
        String name = (username == null || username.isBlank()) ? "friend" : username.trim();
        return "Hello, " + name + "!";
    }
}
