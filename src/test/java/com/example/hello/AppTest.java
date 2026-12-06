package com.example.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

/** Tests App helpers. Test Intelligence selects this class when App.java changes. */
class AppTest {

    @Test
    void argumentWinsOverEnvironment() {
        assertEquals("Ada", App.resolveUser(new String[] {"Ada"}));
    }

    @Test
    void readsNameFromQuery() {
        assertEquals("Ada", App.queryParam("x=1&name=Ada", "name"));
        assertNull(App.queryParam(null, "name"));
        assertNull(App.queryParam("name=", "name"));
    }
}
