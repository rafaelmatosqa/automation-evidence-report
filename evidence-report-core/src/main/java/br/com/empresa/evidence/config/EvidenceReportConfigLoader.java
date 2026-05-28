package br.com.empresa.evidence.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class EvidenceReportConfigLoader {
    private EvidenceReportConfigLoader() {}

    public static EvidenceReportConfig load() {
        Properties properties = new Properties();
        try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream("evidence-report.properties")) {
            if (is != null) properties.load(is);
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao carregar evidence-report.properties", e);
        }

        EvidenceReportConfig.Builder builder = EvidenceReportConfig.builder()
                .reportName(read(properties, "evidence.report.name", "Automation Evidence Report"))
                .documentTitle(read(properties, "evidence.report.title", "Evidence Report"))
                .outputPath(read(properties, "evidence.report.path", "target/extent-report"))
                .fileName(read(properties, "evidence.report.fileName", "index.html"))
                .encoding(read(properties, "evidence.report.encoding", "UTF-8"));

        String theme = read(properties, "evidence.report.theme", "STANDARD");
        builder.theme(ReportTheme.valueOf(theme.toUpperCase()));

        properties.stringPropertyNames().stream()
                .filter(k -> k.startsWith("evidence.project."))
                .forEach(k -> builder.systemInfo(k.replace("evidence.project.", ""), properties.getProperty(k)));
        return builder.build();
    }

    private static String read(Properties props, String key, String defaultValue) {
        String envKey = key.toUpperCase().replace('.', '_');
        String envValue = System.getenv(envKey);
        if (envValue != null && !envValue.isBlank()) return envValue;
        return props.getProperty(key, defaultValue);
    }
}
