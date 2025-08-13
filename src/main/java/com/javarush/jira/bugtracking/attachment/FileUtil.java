package com.javarush.jira.bugtracking.attachment;

import java.io.InputStream;
import java.nio.file.*;
import java.util.Objects;

public class FileUtil {

    public static Path upload(InputStream content, String originalFilename, Path targetDir) {
        Objects.requireNonNull(content, "content");
        Objects.requireNonNull(originalFilename, "originalFilename");
        Objects.requireNonNull(targetDir, "targetDir");

        String cleaned = Paths.get(originalFilename).getFileName().toString();
        try {
            Files.createDirectories(targetDir);
            Path target = targetDir.resolve(cleaned);

            Path tmp = Files.createTempFile(targetDir, cleaned + ".", ".upload");
            try (content) {
                Files.copy(content, tmp, StandardCopyOption.REPLACE_EXISTING);
            }
            Files.move(tmp, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            return target;
        } catch (Exception e) {
            throw new RuntimeException("Failed to upload file: " + cleaned, e);
        }
    }
}
