# rag-lab

A small Java 21 Spring Boot RAG API for a local Ollama server.

The client uses `nomic-embed-text` for embeddings and `qwen3:14b-q4_K_M` for chat
by default. Start Ollama and pull those models before running:

```shell
ollama pull nomic-embed-text
ollama pull qwen3:14b-q4_K_M
mvn spring-boot:run
```

At startup the app indexes documents from `docs/data` (reusing `.raglab/index.json`
when possible). Send a question to `POST /ask` as JSON:

```shell
curl -X POST http://localhost:8080/ask \
  -H "Content-Type: application/json" \
  -d "{\"question\":\"What is the story about?\"}"
```

The response contains the generated answer and the source filenames:

```json
{
  "answer": "The answer...",
  "sources": ["01_red_dead_redemption_2.md"]
}
```

See [feature 39: Expose as Spring Boot App](docs/features/39-Expose-As-SpringBoot-App/readme/README.md)
for the API specification and implementation tasks.

`com.example.raglab.api.OllamaClient` exposes `embed(String text)`, which calls
`POST /api/embeddings` and returns a `double[]`, and `chat(String prompt)`,
which calls `POST /api/chat` with streaming disabled and returns the assistant
message content. Both methods throw `IOException` for HTTP or response errors
and `InterruptedException` if the request is interrupted.

`Main` loads documents recursively from the project-root `docs/data` directory
and creates an embedding for each chunk before accepting questions.