package com.example.hello;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Tests the landing page. Test Intelligence selects this class when Page.java changes. */
class PageTest {

    @Test
    void pageShowsNameVersionAndMessage() {
        String html = Page.render("Ada", "1.2.3", "task-1", "17-abc");
        assertTrue(html.contains("Hello, <span class=\"name\">Ada</span>!"));
        assertTrue(html.contains(">1.2.3<"));
        assertTrue(html.contains("task-1"));
        assertTrue(html.contains("17-abc"));
        assertTrue(html.contains("18 Million Students. Endless Possibilities. One Shared Future."));
        assertTrue(html.contains("Your trusted partner. Making things happen."));
    }

    @Test
    void pageEscapesTheName() {
        String html = Page.render("<script>x</script>", "1", "t", "d");
        assertTrue(html.contains("&lt;script&gt;"));
        assertFalse(html.contains("<script>x"));
    }

    @Test
    void blankNameFallsBackToFriend() {
        assertTrue(Page.render("  ", "1", "t", "d").contains(">friend<"));
    }
}
