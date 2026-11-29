package com.example.raglab.app.service;

import com.example.raglab.api.OllamaClient;
import com.example.raglab.reader.chunker.Chunker;
import com.example.raglab.reader.embedding.ChunkEmbeddingStore;
import com.example.raglab.reader.loader.Document;
import com.example.raglab.reader.loader.DocumentLoader;
import com.example.raglab.reader.search.ChunkSearcher;
import com.example.raglab.reader.search.RagPromptBuilder;
import com.example.raglab.reader.search.SearchResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

@Service
public class RagService {
    private static final Logger logger = LoggerFactory.getLogger(RagService.class);
    private static final Path DOCUMENT_PATH = Path.of("docs", "data");
    private static final Path INDEX_PATH = Path.of(".raglab", "index.json");

    private final OllamaClient ollamaClient;
    private final ChunkSearcher searcher;

    public RagService() throws IOException, InterruptedException {
        long startTime = System.nanoTime();
        ollamaClient = new OllamaClient();
        List<Document> documents = new DocumentLoader().load(DOCUMENT_PATH);
        ChunkEmbeddingStore.IndexingResult indexingResult = new ChunkEmbeddingStore(INDEX_PATH).loadOrBuild(
                documents, new Chunker(), ollamaClient.embeddingModel(), ollamaClient::embed);
        searcher = new ChunkSearcher(indexingResult.chunks(), ollamaClient::embed);

        double elapsedSeconds = (System.nanoTime() - startTime) / 1_000_000_000.0;
        logger.info("Loaded {} chunks ({} newly embedded, {} cached documents) in {} seconds",
                indexingResult.chunks().size(),
                indexingResult.embeddedChunkCount(),
                indexingResult.reusedDocumentCount(),
                String.format("%.2f", elapsedSeconds));
    }

    public AskResponse answer(String question) throws IOException, InterruptedException {
        List<SearchResult> results = searcher.search(question, 5);
        String answer = ollamaClient.chat(RagPromptBuilder.build(question, results));
        List<String> sources = results.stream()
                .map(result -> result.chunk().filename())
                .distinct()
                .toList();
        return new AskResponse(answer, sources);
    }

    public record AskResponse(String answer, List<String> sources) {
    }
}
