package com.example.raglab.reader.embedding;

import com.example.raglab.reader.chunker.Chunk;

import java.util.Objects;

public record ChunkEmbedding(Chunk chunk, double[] embedding) {
    public ChunkEmbedding {
        Objects.requireNonNull(chunk, "chunk");
        Objects.requireNonNull(embedding, "embedding");
    }
}
