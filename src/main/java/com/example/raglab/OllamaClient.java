package com.example.raglab;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public final class OllamaClient {
    private static final String DEFAULT_BASE_URL = "http://localhost:11434";
    private static final String DEFAULT_EMBEDDING_MODEL = "nomic-embed-text";
    private static final String DEFAULT_CHAT_MODEL = "qwen3:14b-q4_K_M";

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final String baseUrl;
    private final String embeddingModel;
    private final String chatModel;

    public OllamaClient() {
        this(DEFAULT_BASE_URL, DEFAULT_EMBEDDING_MODEL, DEFAULT_CHAT_MODEL);
    }

    public OllamaClient(String baseUrl, String embeddingModel, String chatModel) {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
        this.baseUrl = Objects.requireNonNull(baseUrl, "baseUrl").replaceAll("/+$", "");
        this.embeddingModel = Objects.requireNonNull(embeddingModel, "embeddingModel");
        this.chatModel = Objects.requireNonNull(chatModel, "chatModel");
    }

    public double[] embed(String text) throws IOException, InterruptedException {
        Objects.requireNonNull(text, "text");
        ObjectNode body = objectMapper.createObjectNode();
        body.put("model", embeddingModel);
        body.put("prompt", text);

        JsonNode response = post("/api/embeddings", body);
        JsonNode embedding = response.get("embedding");
        if (embedding == null || !embedding.isArray()) {
            throw new IOException("Ollama response did not contain an embedding array");
        }

        double[] vector = new double[embedding.size()];
        for (int i = 0; i < embedding.size(); i++) {
            JsonNode value = embedding.get(i);
            if (!value.isNumber()) {
                throw new IOException("Ollama embedding contains a non-numeric value at index " + i);
            }
            vector[i] = value.doubleValue();
        }
        return vector;
    }

    public String chat(String prompt) throws IOException, InterruptedException {
        Objects.requireNonNull(prompt, "prompt");
        ObjectNode body = objectMapper.createObjectNode();
        body.put("model", chatModel);
        body.put("think", false);
        body.put("stream", false);
        ArrayNode messages = body.putArray("messages");
        messages.addObject()
                .put("role", "system")
                .put("content", "You are a concise assistant.");
        messages.addObject()
                .put("role", "user")
                .put("content", prompt);

        JsonNode response = post("/api/chat", body);
        JsonNode content = response.path("message").path("content");
        if (!content.isTextual()) {
            throw new IOException("Ollama response did not contain message content");
        }
        return content.textValue();
    }

    private JsonNode post(String path, ObjectNode body) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + path))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(
                        objectMapper.writeValueAsString(body), StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> response = httpClient.send(
                request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IOException("Ollama request failed with HTTP " + response.statusCode()
                    + ": " + response.body());
        }
        return objectMapper.readTree(response.body());
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        String prompt = args.length == 0 ? "What is retrieval-augmented generation?" : String.join(" ", args);
        OllamaClient client = new OllamaClient();

        double[] embedding = client.embed(prompt);
        System.out.println("Embedding dimensions: " + embedding.length);
        System.out.println("Chat response: " + client.chat(prompt));
    }
}
