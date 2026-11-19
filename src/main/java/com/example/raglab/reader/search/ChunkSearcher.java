package com.example.raglab.reader.search;

import com.example.raglab.reader.embedding.ChunkEmbedding;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public final class ChunkSearcher {
    private final List<ChunkEmbedding> indexedChunks;
    private final EmbeddingFunction embeddingFunction;

    public ChunkSearcher(List<ChunkEmbedding> indexedChunks, EmbeddingFunction embeddingFunction) {
        this.indexedChunks = List.copyOf(Objects.requireNonNull(indexedChunks, "indexedChunks"));
        this.embeddingFunction = Objects.requireNonNull(embeddingFunction, "embeddingFunction");
    }

    public List<SearchResult> search(String question, int k) throws IOException, InterruptedException {
        Objects.requireNonNull(question, "question");
        if (k < 0) {
            throw new IllegalArgumentException("k must not be negative");
        }
        if (k == 0 || indexedChunks.isEmpty()) {
            return List.of();
        }

        double[] questionEmbedding = embeddingFunction.embed(question);
        return indexedChunks.stream()
                .map(item -> new SearchResult(
                        item.chunk(), cosine(questionEmbedding, item.embedding())))
                .sorted(Comparator.comparingDouble(SearchResult::score).reversed())
                .limit(k)
                .toList();
    }

    public static double cosine(double[] a, double[] b) {
        Objects.requireNonNull(a, "a");
        Objects.requireNonNull(b, "b");
        if (a.length != b.length) {
            throw new IllegalArgumentException("Vectors must have the same dimensions");
        }

        double dotProduct = 0.0;
        double aMagnitudeSquared = 0.0;
        double bMagnitudeSquared = 0.0;
        for (int i = 0; i < a.length; i++) {
            dotProduct += a[i] * b[i];
            aMagnitudeSquared += a[i] * a[i];
            bMagnitudeSquared += b[i] * b[i];
        }

        if (aMagnitudeSquared == 0.0 || bMagnitudeSquared == 0.0) {
            return 0.0;
        }

        double similarity = dotProduct / (Math.sqrt(aMagnitudeSquared) * Math.sqrt(bMagnitudeSquared));
        return Math.clamp(similarity, -1.0, 1.0);
    }

    @FunctionalInterface
    public interface EmbeddingFunction {
        double[] embed(String text) throws IOException, InterruptedException;
    }
}
