package br.com.empresa.evidence.logger;

import br.com.empresa.evidence.core.EvidenceTestManager;
import br.com.empresa.evidence.util.HtmlSanitizer;
import com.aventstack.extentreports.Status;

public final class EvidenceLogger {

    private EvidenceLogger() {}

    public static void step(String description) {
        EvidenceTestManager.getTest()
                .log(Status.INFO, "<b>[STEP]</b> " + HtmlSanitizer.escape(description));
    }

    public static void context(String key, String value) {
        EvidenceTestManager.getTest()
                .log(Status.INFO, "<b>[CONTEXT]</b> " + HtmlSanitizer.escape(key) + " = " + HtmlSanitizer.escape(value));
    }

    public static void request(String method, String endpoint, Object body) {
        EvidenceTestManager.getTest().info("""
                <b>[REQUEST]</b><br>
                Método: %s<br>
                Endpoint: %s<br>
                Body:<br><pre>%s</pre>
                """.formatted(
                HtmlSanitizer.escape(method),
                HtmlSanitizer.escape(endpoint),
                HtmlSanitizer.escape(body)
        ));
    }

    public static void response(int statusCode, String body) {
        EvidenceTestManager.getTest().info("""
                <b>[RESPONSE]</b><br>
                Status code: %s<br>
                Body:<br><pre>%s</pre>
                """.formatted(
                statusCode,
                HtmlSanitizer.escape(body)
        ));
    }

    public static void database(String query, Object result) {
        EvidenceTestManager.getTest().info("""
                <b>[DATABASE]</b><br>
                Query:<br><pre>%s</pre>
                Resultado:<br><pre>%s</pre>
                """.formatted(
                HtmlSanitizer.escape(query),
                HtmlSanitizer.escape(result)
        ));
    }

    public static void kafka(String topic, String payload) {
        EvidenceTestManager.getTest().info("""
                <b>[KAFKA]</b><br>
                Tópico: %s<br>
                Payload:<br><pre>%s</pre>
                """.formatted(
                HtmlSanitizer.escape(topic),
                HtmlSanitizer.escape(payload)
        ));
    }

    public static void validation(String message) {
        EvidenceTestManager.getTest()
                .pass("<b>[VALIDATION]</b> " + HtmlSanitizer.escape(message));
    }

    public static void info(String message) {
        EvidenceTestManager.getTest()
                .info(HtmlSanitizer.escape(message));
    }

    public static void warn(String message) {
        EvidenceTestManager.getTest()
                .warning(HtmlSanitizer.escape(message));
    }

    public static void pass(String message) {
        EvidenceTestManager.getTest()
                .pass(HtmlSanitizer.escape(message));
    }

    public static void fail(String message) {
        EvidenceTestManager.getTest()
                .fail(HtmlSanitizer.escape(message));
    }

    public static void fail(Throwable e) {
        EvidenceTestManager.getTest().fail(e);
    }
}