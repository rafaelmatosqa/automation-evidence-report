package br.com.empresa.evidence.core;

import java.time.Instant;

/**
 * Context for a single evidence/test execution.
 */
public class EvidenceContext {
    private static final ThreadLocal<EvidenceContext> CONTEXT = new ThreadLocal<>();

    public EvidenceContext(String testName) {
    }

    public static void start(String testName) {
        CONTEXT.set(new EvidenceContext(testName));
    }

    public static EvidenceContext get() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }
}