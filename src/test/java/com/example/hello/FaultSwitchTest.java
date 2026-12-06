package com.example.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Tests the bad-release switch. Test Intelligence selects this class when FaultSwitch.java changes. */
class FaultSwitchTest {

    @Test
    void neverFailsHealthChecksAndRespectsRate() {
        assertFalse(FaultSwitch.shouldFail(0, "curl/8", 0.0));
        assertTrue(FaultSwitch.shouldFail(100, "curl/8", 0.99));
        assertFalse(FaultSwitch.shouldFail(100, "ELB-HealthChecker/2.0", 0.0));
        assertTrue(FaultSwitch.shouldFail(50, "curl/8", 0.10));
        assertFalse(FaultSwitch.shouldFail(50, "curl/8", 0.90));
    }

    @Test
    void parsesAndClampsTheRate() {
        assertEquals(0, FaultSwitch.parse(null));
        assertEquals(0, FaultSwitch.parse("abc"));
        assertEquals(25, FaultSwitch.parse(" 25 "));
        assertEquals(100, FaultSwitch.parse("250"));
        assertEquals(0, FaultSwitch.parse("-5"));
    }
}
