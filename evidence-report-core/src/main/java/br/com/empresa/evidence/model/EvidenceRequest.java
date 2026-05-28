package br.com.empresa.evidence.model;

import java.util.Map;

public record EvidenceRequest(String method, String endpoint, Map<String, ?> headers, Object body) {}
