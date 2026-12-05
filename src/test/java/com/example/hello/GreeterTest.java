package com.example.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GreeterTest {

    @Test
    void greetsByName() {
        assertEquals("Hello, Wenyi!", Greeter.hello("Wenyi"));
    }

    @Test
    void fallsBackWhenNameMissing() {
        assertEquals("Hello, friend!", Greeter.hello(null));
        assertEquals("Hello, friend!", Greeter.hello("   "));
    }

    @Test
    void thankYouMessageIsPresent() {
        assertTrue(Greeter.THANK_YOU.startsWith("Behind every student success story"));
        assertTrue(Greeter.THANK_YOU.endsWith("Thank you for making a difference."));
    }

    @Test
    void argumentWinsOverEnvironment() {
        assertEquals("Ada", App.resolveUser(new String[] {"Ada"}));
    }
}
