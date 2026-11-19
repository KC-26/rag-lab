package com.example.raglab.reader.embedding;

import com.example.raglab.reader.chunker.Chunker;
import com.example.raglab.reader.loader.Document;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ChunkEmbeddingStoreTest {
    @TempDir
    Path temporaryDirectory;

    @Test
    void unchangedDocumentsReusePersistedEmbeddings() throws Exception {
        ChunkEmbeddingStore store = new ChunkEmbeddingStore(temporaryDirectory.resolve("index.json"));
        AtomicInteger embeddingCalls = new AtomicInteger();
        EmbeddingFunction embedder = text -> {
            embeddingCalls.incrementAndGet();
            return new double[]{text.length(), 1.0};
        };
        List<Document> documents = List.of(new Document("doc.md", "document text"));

        ChunkEmbeddingStore.IndexingResult first = store.loadOrBuild(
                documents, new Chunker(), "test-model", embedder);
        ChunkEmbeddingStore.IndexingResult second = store.loadOrBuild(
                documents, new Chunker(), "test-model", embedder);

        assertEquals(1, first.embeddedChunkCount());
        assertEquals(0, first.reusedDocumentCount());
        assertEquals(0, second.embeddedChunkCount());
        assertEquals(1, second.reusedDocumentCount());
        assertEquals(1, embeddingCalls.get());
        assertEquals(first.chunks().getFirst().chunk(), second.chunks().getFirst().chunk());
        assertEquals(first.chunks().getFirst().embedding()[0], second.chunks().getFirst().embedding()[0]);
    }

    @Test
    void changedDocumentContentIsReembedded() throws Exception {
        ChunkEmbeddingStore store = new ChunkEmbeddingStore(temporaryDirectory.resolve("index.json"));
        AtomicInteger embeddingCalls = new AtomicInteger();
        EmbeddingFunction embedder = text -> {
            embeddingCalls.incrementAndGet();
            return new double[]{text.length()};
        };

        store.loadOrBuild(List.of(new Document("doc.md", "old content")),
                new Chunker(), "test-model", embedder);
        ChunkEmbeddingStore.IndexingResult changed = store.loadOrBuild(
                List.of(new Document("doc.md", "new content")),
                new Chunker(), "test-model", embedder);

        assertEquals(1, changed.embeddedChunkCount());
        assertEquals(0, changed.reusedDocumentCount());
        assertEquals(2, embeddingCalls.get());
    }
}
