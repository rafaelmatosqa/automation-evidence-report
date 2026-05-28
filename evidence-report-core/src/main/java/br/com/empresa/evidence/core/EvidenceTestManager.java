package br.com.empresa.evidence.core;

import com.aventstack.extentreports.ExtentTest;

public final class EvidenceTestManager {

    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private EvidenceTestManager() {}

    public static void startTest(String testName, String description) {
        ExtentTest extentTest = EvidenceReport.getExtent().createTest(testName, description);
        TEST.set(extentTest);
        EvidenceContext.start(testName);
    }

    public static ExtentTest getTest() {
        ExtentTest extentTest = TEST.get();

        if (extentTest == null) {
            extentTest = EvidenceReport.getExtent().createTest("Teste sem contexto");
            TEST.set(extentTest);
        }

        return extentTest;
    }

    public static void endTest() {
        EvidenceContext.clear();
        TEST.remove();
    }

    public static void unload() {
        EvidenceContext.clear();
        TEST.remove();
    }
}