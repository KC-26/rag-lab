package com.example.raglab.reader.chunker;

import com.example.raglab.reader.loader.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Chunker {
    public static final int DEFAULT_CHUNK_SIZE = 500;
    public static final int DEFAULT_OVERLAP = 50;

    private final int chunkSize;
    private final int overlap;

    public Chunker() {
        this(DEFAULT_CHUNK_SIZE, DEFAULT_OVERLAP);
    }

    public Chunker(int chunkSize, int overlap) {
        if (chunkSize <= 0) {
            throw new IllegalArgumentException("chunkSize must be positive");
        }
        if (overlap < 0 || overlap >= chunkSize) {
            throw new IllegalArgumentException("overlap must be between 0 and chunkSize - 1");
        }
        this.chunkSize = chunkSize;
        this.overlap = overlap;
    }

    public int chunkSize() {
        return chunkSize;
    }

    public int overlap() {
        return overlap;
    }

    public List<Chunk> chunk(Document document) {
        Objects.requireNonNull(document, "document");
        Objects.requireNonNull(document.text(), "document.text");
        Objects.requireNonNull(document.filename(), "document.filename");

        String text = document.text();
        if (text.isEmpty()) {
            return List.of();
        }

        List<Chunk> chunks = new ArrayList<>();
        int step = chunkSize - overlap;
        for (int start = 0, index = 0; start < text.length(); start += step, index++) {
            int end = Math.min(start + chunkSize, text.length());
            chunks.add(new Chunk(document.filename(), index, text.substring(start, end)));
        }
        return List.copyOf(chunks);
    }
}
