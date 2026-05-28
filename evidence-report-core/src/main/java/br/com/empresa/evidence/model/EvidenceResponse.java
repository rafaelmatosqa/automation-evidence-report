package br.com.empresa.evidence.model;

import java.util.Map;

public record EvidenceResponse(int statusCode, Map<String, ?> headers, Object body) {}
