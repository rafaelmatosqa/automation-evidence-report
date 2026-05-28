package br.com.empresa.evidence.config;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class EvidenceReportConfig {
    private final String reportName;
    private final String documentTitle;
    private final String outputPath;
    private final String fileName;
    private final ReportTheme theme;
    private final String encoding;
    private final Map<String, String> systemInfo;

    private EvidenceReportConfig(Builder builder) {
        this.reportName = builder.reportName;
        this.documentTitle = builder.documentTitle;
        this.outputPath = builder.outputPath;
        this.fileName = builder.fileName;
        this.theme = builder.theme;
        this.encoding = builder.encoding;
        this.systemInfo = Map.copyOf(builder.systemInfo);
    }

    public static Builder builder() { return new Builder(); }
    public static EvidenceReportConfig defaultConfig() { return builder().build(); }

    public String getReportName() { return reportName; }
    public String getDocumentTitle() { return documentTitle; }
    public String getOutputPath() { return outputPath; }
    public String getFileName() { return fileName; }
    public ReportTheme getTheme() { return theme; }
    public String getEncoding() { return encoding; }
    public Map<String, String> getSystemInfo() { return systemInfo; }
    public String getReportFilePath() { return outputPath + "/" + fileName; }

    public static class Builder {
        private String reportName = "Automation Evidence Report";
        private String documentTitle = "Evidence Report";
        private String outputPath = "target/extent-report";
        private String fileName = "index.html";
        private ReportTheme theme = ReportTheme.DARK;
        private String encoding = "UTF-8";
        private final Map<String, String> systemInfo = new LinkedHashMap<>();

        public Builder reportName(String reportName) { this.reportName = Objects.requireNonNullElse(reportName, this.reportName); return this; }
        public Builder documentTitle(String documentTitle) { this.documentTitle = Objects.requireNonNullElse(documentTitle, this.documentTitle); return this; }
        public Builder outputPath(String outputPath) { this.outputPath = Objects.requireNonNullElse(outputPath, this.outputPath); return this; }
        public Builder fileName(String fileName) { this.fileName = Objects.requireNonNullElse(fileName, this.fileName); return this; }
        public void theme(ReportTheme theme) { this.theme = Objects.requireNonNullElse(theme, this.theme);
        }
        public Builder encoding(String encoding) { this.encoding = Objects.requireNonNullElse(encoding, this.encoding); return this; }
        public void systemInfo(String key, String value) { if (key != null && value != null) this.systemInfo.put(key, value);
        }
        public Builder systemInfo(Map<String, String> values) { if (values != null) values.forEach(this::systemInfo); return this; }
        public EvidenceReportConfig build() { return new EvidenceReportConfig(this); }
    }
}
