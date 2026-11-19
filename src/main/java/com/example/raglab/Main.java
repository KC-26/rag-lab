package com.example.raglab;

import com.example.raglab.api.OllamaClient;
import com.example.raglab.reader.chunker.Chunk;
import com.example.raglab.reader.chunker.Chunker;
import com.example.raglab.reader.embedding.ChunkEmbedding;
import com.example.raglab.reader.loader.Document;
import com.example.raglab.reader.loader.DocumentLoader;
import com.example.raglab.reader.search.ChunkSearcher;
import com.example.raglab.reader.search.RagPromptBuilder;
import com.example.raglab.reader.search.SearchResult;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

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

        ChunkSearcher searcher = new ChunkSearcher(indexedChunks, ollamaClient::embed);
        if (args.length > 0) {
            answerQuestion(String.join(" ", args), searcher, ollamaClient);
            return;
        }

        runQuestionLoop(searcher, ollamaClient);
    }

    private static void runQuestionLoop(ChunkSearcher searcher, OllamaClient ollamaClient)
            throws IOException, InterruptedException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        while (true) {
            System.out.print("\nQuestion (or 'exit' to quit): ");
            System.out.flush();
            String question = input.readLine();
            if (question == null || question.trim().equalsIgnoreCase("exit")
                    || question.trim().equalsIgnoreCase("quit")) {
                return;
            }
            if (question.isBlank()) {
                continue;
            }
            answerQuestion(question, searcher, ollamaClient);
        }
    }

    private static void answerQuestion(
            String question, ChunkSearcher searcher, OllamaClient ollamaClient)
            throws IOException, InterruptedException {
        List<SearchResult> results = searcher.search(question, 5);
        String prompt = RagPromptBuilder.build(question, results);
        String answer = ollamaClient.chat(prompt);

        StringJoiner sources = new StringJoiner(", ");
        results.stream()
                .map(result -> result.chunk().filename())
                .distinct()
                .forEach(sources::add);

        System.out.println("\nAnswer:\n" + answer);
        System.out.println("Sources: " + (sources.length() == 0 ? "None" : sources));
    }
}
