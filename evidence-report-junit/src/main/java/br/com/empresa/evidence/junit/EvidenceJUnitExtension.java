package br.com.empresa.evidence.junit;

import br.com.empresa.evidence.config.EvidenceReportConfig;
import br.com.empresa.evidence.core.EvidenceContext;
import br.com.empresa.evidence.core.EvidenceReport;
import br.com.empresa.evidence.core.EvidenceTestManager;
import br.com.empresa.evidence.logger.EvidenceLogger;
import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.BeforeTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public class EvidenceJUnitExtension implements BeforeAllCallback, BeforeTestExecutionCallback, AfterTestExecutionCallback, AfterAllCallback {
    @Override
    public void beforeAll(ExtensionContext context) { EvidenceReport.start(EvidenceReportConfig.builder().build()); }

    @Override
    public void beforeTestExecution(ExtensionContext context) {
        EvidenceTestManager.startTest(context.getDisplayName(), "");
        EvidenceLogger.info("Início do teste: " + context.getDisplayName());
    }

    @Override
    public void afterTestExecution(ExtensionContext context) {
        context.getExecutionException().ifPresentOrElse(
                throwable -> { EvidenceLogger.fail("Teste finalizado com falha"); EvidenceLogger.fail(throwable); },
                () -> EvidenceLogger.pass("Teste finalizado com sucesso")
        );
        EvidenceTestManager.unload();
        EvidenceContext.clear();
    }

    @Override
    public void afterAll(ExtensionContext context) { EvidenceReport.flush(); }
}
