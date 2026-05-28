package br.com.empresa.evidence.util;

public final class HtmlSanitizer {

    private HtmlSanitizer() {}

    public static String escape(Object value) {
        if (value == null) {
            return "";
        }

        return String.valueOf(value)
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}