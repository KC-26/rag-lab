package com.example.raglab;

import com.example.raglab.api.OllamaClient;
import com.example.raglab.reader.chunker.Chunk;
import com.example.raglab.reader.chunker.Chunker;
import com.example.raglab.reader.embedding.ChunkEmbedding;
import com.example.raglab.reader.loader.Document;
import com.example.raglab.reader.loader.DocumentLoader;
import com.example.raglab.reader.search.ChunkSearcher;
import com.example.raglab.reader.search.SearchResult;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class Main {
    private static final Path DOCUMENT_PATH = Path.of("docs", "data");

    private Main() {
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        if (args.length == 0) {
            throw new IllegalArgumentException("Usage: Main <question>");
        }

        long startTime = System.nanoTime();
        DocumentLoader documentLoader = new DocumentLoader();
        Chunker chunker = new Chunker();
        OllamaClient ollamaClient = new OllamaClient();
        List<Document> documents = documentLoader.load(DOCUMENT_PATH);
        List<ChunkEmbedding> indexedChunks = new ArrayList<>();

        for (Document document : documents) {
            for (Chunk chunk : chunker.chunk(document)) {
                indexedChunks.add(new ChunkEmbedding(chunk, ollamaClient.embed(chunk.text())));
            }
        }

        double elapsedSeconds = (System.nanoTime() - startTime) / 1_000_000_000.0;
        System.out.printf("Indexed %d chunks in %.2f seconds.%n",
                indexedChunks.size(), elapsedSeconds);

        String question = String.join(" ", args);
        ChunkSearcher searcher = new ChunkSearcher(indexedChunks, ollamaClient::embed);
        List<SearchResult> results = searcher.search(question, 15);
        System.out.printf("Top %d chunks for: %s%n", results.size(), question);
        for (SearchResult result : results) {
            System.out.printf("[%s #%d] score=%.4f%n%s%n%n========================================================================================",
                    result.chunk().filename(),
                    result.chunk().index(),
                    result.score(),
                    result.chunk().text());
        }
    }
}
