package br.com.empresa.evidence.testng;

import br.com.empresa.evidence.config.EvidenceReportConfig;
import br.com.empresa.evidence.config.EvidenceReportConfigLoader;
import br.com.empresa.evidence.core.EvidenceContext;
import br.com.empresa.evidence.core.EvidenceReport;
import br.com.empresa.evidence.core.EvidenceTestManager;
import br.com.empresa.evidence.logger.EvidenceLogger;
import org.testng.*;

public class EvidenceTestNgListener implements ITestListener , ISuiteListener {
    @Override
    public void onStart(ITestContext context) { EvidenceReport.start(EvidenceReportConfig.builder().build()); }


    @Override
    public void onTestSkipped(ITestResult result) {
        EvidenceLogger.warn("Teste ignorado: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) EvidenceLogger.fail(result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        EvidenceReport.flush();
        EvidenceTestManager.unload();
        EvidenceContext.clear();
    }

    @Override
    public void onStart(ISuite suite) {
        EvidenceReport.start(EvidenceReportConfigLoader.load());
    }


    @Override
    public void onTestStart(ITestResult result) {
        EvidenceTestManager.startTest(
                result.getMethod().getMethodName(),
                result.getMethod().getDescription()
        );
        EvidenceLogger.step("Iniciando teste");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        EvidenceLogger.validation("Teste finalizado com sucesso");
        EvidenceTestManager.endTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        EvidenceTestManager.getTest().fail(result.getThrowable());
        EvidenceTestManager.endTest();
    }

    @Override
    public void onFinish(ISuite suite) {
        EvidenceReport.flush();
    }
}
