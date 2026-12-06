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

    @Test
    void pageShowsVersionAndThanks() {
        String html = App.page("Hello, Ada!", "1.2.3", "task-1");
        assertTrue(html.contains("Version 1.2.3"));
        assertTrue(html.contains("Thank you for making a difference."));
        assertTrue(html.contains("task-1"));
    }

    @Test
    void faultSwitchNeverFailsHealthChecksAndRespectsRate() {
        assertEquals(false, App.shouldFail(0, "curl/8", 0.0));
        assertEquals(true, App.shouldFail(100, "curl/8", 0.99));
        assertEquals(false, App.shouldFail(100, "ELB-HealthChecker/2.0", 0.0));
        assertEquals(true, App.shouldFail(50, "curl/8", 0.10));
        assertEquals(false, App.shouldFail(50, "curl/8", 0.90));
    }

    @Test
    void readsNameFromQuery() {
        assertEquals("Ada", App.queryParam("x=1&name=Ada", "name"));
        assertEquals(null, App.queryParam(null, "name"));
    }
}
