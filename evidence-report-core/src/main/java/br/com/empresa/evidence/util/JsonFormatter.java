package br.com.empresa.evidence.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

public final class JsonFormatter {
    private static final ObjectMapper MAPPER = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    private JsonFormatter() {}

    public static String pretty(Object value) {
        if (value == null) return "";
        if (value instanceof String text) return prettyString(text);
        try { return MAPPER.writeValueAsString(value); } catch (Exception e) { return String.valueOf(value); }
    }

    private static String prettyString(String text) {
        String trimmed = text.trim();
        if (!(trimmed.startsWith("{") || trimmed.startsWith("["))) return text;
        try { return MAPPER.writeValueAsString(MAPPER.readTree(trimmed)); } catch (Exception e) { return text; }
    }
}
