package com.example.raglab.reader.search;

import com.example.raglab.reader.chunker.Chunk;
import com.example.raglab.reader.embedding.ChunkEmbedding;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ChunkSearcherTest {
    @Test
    void identicalVectorsHaveCosineSimilarityOne() {
        assertEquals(1.0, ChunkSearcher.cosine(new double[]{1.0, 2.0}, new double[]{1.0, 2.0}), 1.0e-12);
    }

    @Test
    void orthogonalVectorsHaveCosineSimilarityZero() {
        assertEquals(0.0, ChunkSearcher.cosine(new double[]{1.0, 0.0}, new double[]{0.0, 1.0}), 1.0e-12);
    }

    @Test
    void searchReturnsChunksInDescendingSimilarityOrder() throws Exception {
        List<ChunkEmbedding> index = List.of(
                new ChunkEmbedding(new Chunk("low.txt", 0, "low"), new double[]{0.0, 1.0}),
                new ChunkEmbedding(new Chunk("high.txt", 0, "high"), new double[]{1.0, 0.0}),
                new ChunkEmbedding(new Chunk("middle.txt", 0, "middle"), new double[]{1.0, 1.0}));
        ChunkSearcher searcher = new ChunkSearcher(index, question -> new double[]{1.0, 0.0});

        List<SearchResult> results = searcher.search("question", 3);

        assertEquals(List.of("high.txt", "middle.txt", "low.txt"),
                results.stream().map(result -> result.chunk().filename()).toList());
        assertEquals(1.0, results.getFirst().score(), 1.0e-12);
        assertEquals(0.0, results.getLast().score(), 1.0e-12);
    }
}
