package com.example.raglab.reader.embedding;

import com.example.raglab.reader.chunker.Chunk;
import com.example.raglab.reader.chunker.Chunker;
import com.example.raglab.reader.loader.Document;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class ChunkEmbeddingStore {
    private static final int FORMAT_VERSION = 1;

    private final Path cachePath;
    private final ObjectMapper objectMapper;

    public ChunkEmbeddingStore(Path cachePath) {
        this.cachePath = Objects.requireNonNull(cachePath, "cachePath");
        this.objectMapper = new ObjectMapper();
    }

    public IndexingResult loadOrBuild(
            List<Document> documents,
            Chunker chunker,
            String embeddingModel,
            EmbeddingFunction embeddingFunction) throws IOException, InterruptedException {
        Objects.requireNonNull(documents, "documents");
        Objects.requireNonNull(chunker, "chunker");
        Objects.requireNonNull(embeddingModel, "embeddingModel");
        Objects.requireNonNull(embeddingFunction, "embeddingFunction");

        CacheSnapshot cache = readCache();
        Map<String, DocumentEntry> cachedDocuments = cacheMatches(cache, chunker, embeddingModel)
                ? entriesByFilename(cache.documents())
                : Map.of();

        List<DocumentEntry> updatedEntries = new ArrayList<>(documents.size());
        List<ChunkEmbedding> allChunks = new ArrayList<>();
        int embeddedChunkCount = 0;
        int reusedDocumentCount = 0;

        for (Document document : documents) {
            String hash = sha256(document.text());
            List<Chunk> expectedChunks = chunker.chunk(document);
            DocumentEntry cachedDocument = cachedDocuments.get(document.filename());
            if (cachedDocument != null
                    && cachedDocument.contentHash().equals(hash)
                    && hasExpectedChunks(cachedDocument.chunks(), expectedChunks)) {
                updatedEntries.add(cachedDocument);
                allChunks.addAll(cachedDocument.chunks());
                reusedDocumentCount++;
                continue;
            }

            List<ChunkEmbedding> embeddings = new ArrayList<>(expectedChunks.size());
            for (Chunk chunk : expectedChunks) {
                embeddings.add(new ChunkEmbedding(chunk, embeddingFunction.embed(chunk.text())));
            }
            updatedEntries.add(new DocumentEntry(document.filename(), hash, List.copyOf(embeddings)));
            allChunks.addAll(embeddings);
            embeddedChunkCount += embeddings.size();
        }

        writeCache(new CacheSnapshot(
                FORMAT_VERSION,
                chunker.chunkSize(),
                chunker.overlap(),
                embeddingModel,
                List.copyOf(updatedEntries)));
        return new IndexingResult(List.copyOf(allChunks), embeddedChunkCount, reusedDocumentCount);
    }

    private CacheSnapshot readCache() throws IOException {
        if (!Files.exists(cachePath)) {
            return null;
        }
        return objectMapper.readValue(cachePath.toFile(), CacheSnapshot.class);
    }

    private boolean cacheMatches(CacheSnapshot cache, Chunker chunker, String embeddingModel) {
        return cache != null
                && cache.formatVersion() == FORMAT_VERSION
                && cache.chunkSize() == chunker.chunkSize()
                && cache.overlap() == chunker.overlap()
                && embeddingModel.equals(cache.embeddingModel())
                && cache.documents() != null;
    }

    private Map<String, DocumentEntry> entriesByFilename(List<DocumentEntry> entries) throws IOException {
        Map<String, DocumentEntry> byFilename = new HashMap<>();
        for (DocumentEntry entry : entries) {
            if (entry == null || entry.filename() == null || entry.contentHash() == null || entry.chunks() == null) {
                throw new IOException("Embedding cache contains an incomplete document entry");
            }
            byFilename.put(entry.filename(), entry);
        }
        return byFilename;
    }

    private boolean hasExpectedChunks(List<ChunkEmbedding> cachedChunks, List<Chunk> expectedChunks) {
        if (cachedChunks == null || cachedChunks.size() != expectedChunks.size()) {
            return false;
        }
        for (int i = 0; i < expectedChunks.size(); i++) {
            ChunkEmbedding cached = cachedChunks.get(i);
            if (cached == null || cached.embedding() == null || !expectedChunks.get(i).equals(cached.chunk())) {
                return false;
            }
        }
        return true;
    }

    private void writeCache(CacheSnapshot cache) throws IOException {
        Path parent = cachePath.toAbsolutePath().getParent();
        Files.createDirectories(parent);
        Path temporaryFile = Files.createTempFile(parent, cachePath.getFileName().toString(), ".tmp");
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(temporaryFile.toFile(), cache);
            try {
                Files.move(temporaryFile, cachePath,
                        StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporaryFile, cachePath, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporaryFile);
        }
    }

    private String sha256(String text) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(text.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not available", e);
        }
    }

    public record IndexingResult(
            List<ChunkEmbedding> chunks, int embeddedChunkCount, int reusedDocumentCount) {
    }

    private record CacheSnapshot(
            int formatVersion,
            int chunkSize,
            int overlap,
            String embeddingModel,
            List<DocumentEntry> documents) {
    }

    private record DocumentEntry(String filename, String contentHash, List<ChunkEmbedding> chunks) {
    }
}
