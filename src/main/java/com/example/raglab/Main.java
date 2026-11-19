package com.example.raglab;

import com.example.raglab.api.OllamaClient;
import com.example.raglab.reader.chunker.Chunk;
import com.example.raglab.reader.chunker.Chunker;
import com.example.raglab.reader.embedding.ChunkEmbedding;
import com.example.raglab.reader.loader.Document;
import com.example.raglab.reader.loader.DocumentLoader;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class Main {
    private static final Path DOCUMENT_PATH = Path.of("docs", "data");

    private Main() {
    }

    public static void main(String[] args) throws IOException, InterruptedException {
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

        if (args.length > 0) {
            String question = String.join(" ", args);
            System.out.println("Chat response: " + ollamaClient.chat(question));
        }
    }
}
