package br.com.empresa.evidence.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FileEvidenceWriter {
    private FileEvidenceWriter() {}

    public static Path write(String directory, String fileName, String content) {
        try {
            Path dir = Path.of(directory);
            Files.createDirectories(dir);
            Path file = dir.resolve(fileName);
            Files.writeString(file, content == null ? "" : content, StandardCharsets.UTF_8);
            return file;
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao gravar evidência em arquivo", e);
        }
    }
}
