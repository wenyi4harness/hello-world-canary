package com.example.hello;

/**
 * Demo "bad release" switch. FAULT_RATE (0-100, set by the pipeline in the ECS task
 * definition) is the percentage of requests answered with HTTP 500. Load balancer
 * health checks are never failed, so the task stays registered and the failure shows
 * up the way a real bug would: as errors on user traffic.
 */
final class FaultSwitch {

    private FaultSwitch() {
    }

    static int rate() {
        return parse(System.getenv("FAULT_RATE"));
    }

    static int parse(String value) {
        try {
            int rate = Integer.parseInt(value == null ? "0" : value.trim());
            return Math.max(0, Math.min(100, rate));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    static boolean shouldFail(int rate, String userAgent, double random) {
        if (rate <= 0) {
            return false;
        }
        if (userAgent != null && userAgent.startsWith("ELB-HealthChecker")) {
            return false;
        }
        return random * 100 < rate;
    }
}
