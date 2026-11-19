package com.example.raglab.reader.search;

import com.example.raglab.reader.chunker.Chunk;

import java.util.Objects;

public record SearchResult(Chunk chunk, double score) {
    public SearchResult {
        Objects.requireNonNull(chunk, "chunk");
    }
}
