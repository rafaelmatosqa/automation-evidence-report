package br.com.empresa.evidence.model;

public record EvidenceKafka(String topic, String key, Object payload, Integer partition, Long offset) {}
