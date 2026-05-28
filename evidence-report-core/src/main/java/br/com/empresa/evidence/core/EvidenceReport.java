package br.com.empresa.evidence.core;

import br.com.empresa.evidence.config.EvidenceReportConfig;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Files;
import java.nio.file.Path;

public final class EvidenceReport {

    private static ExtentReports extent;

    private EvidenceReport() {}

    public static synchronized void start(EvidenceReportConfig config) {
        if (extent != null) {
            return;
        }

        try {
            Files.createDirectories(Path.of(config.getOutputPath()));

            String reportFile = Path.of(
                    config.getOutputPath(),
                    config.getFileName()
            ).toString();

            ExtentSparkReporter reporter = new ExtentSparkReporter(reportFile);

            reporter.config().setReportName(config.getReportName());
            reporter.config().setDocumentTitle(config.getDocumentTitle());

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            config.getSystemInfo().forEach(extent::setSystemInfo);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao iniciar Evidence Report", e);
        }
    }

    public static ExtentReports getExtent() {
        if (extent == null) {
            start(EvidenceReportConfig.defaultConfig());
        }
        return extent;
    }

    public static synchronized void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}