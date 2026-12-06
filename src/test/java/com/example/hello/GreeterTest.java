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
    void pageShowsNameVersionAndMessage() {
        String html = App.page("Ada", "1.2.3", "task-1");
        assertTrue(html.contains("Hello, <span class=\"name\">Ada</span>!"));
        assertTrue(html.contains(">1.2.3<"));
        assertTrue(html.contains("task-1"));
        assertTrue(html.contains("18 Million Students. Endless Possibilities. One Shared Future."));
        assertTrue(html.contains("Your trusted partner. Making things happen."));
    }

    @Test
    void pageEscapesTheName() {
        String html = App.page("<script>x</script>", "1", "t");
        assertTrue(html.contains("&lt;script&gt;"));
        assertTrue(!html.contains("<script>x"));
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
