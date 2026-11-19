package com.example.raglab.reader.loader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public final class DocumentLoader {
    public List<Document> load(Path path) throws IOException {
        Objects.requireNonNull(path, "path");

        if (Files.isRegularFile(path)) {
            return List.of(readDocument(path, path.getFileName().toString()));
        }
        if (!Files.isDirectory(path)) {
            throw new IOException("Path is not a regular file or directory: " + path);
        }

        List<Path> paths;
        try (Stream<Path> files = Files.walk(path)) {
            paths = files
                    .filter(Files::isRegularFile)
                    .sorted(Comparator.comparing(file -> path.relativize(file).toString()))
                    .toList();
        }

        List<Document> documents = new ArrayList<>(paths.size());
        for (Path file : paths) {
            documents.add(readDocument(file, path.relativize(file).toString()));
        }
        return List.copyOf(documents);
    }

    private Document readDocument(Path path, String filename) throws IOException {
        return new Document(filename, Files.readString(path, StandardCharsets.UTF_8));
    }
}
