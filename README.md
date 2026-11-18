# rag-lab

A small Java 21 Maven client for a local Ollama server.

The client uses `nomic-embed-text` for embeddings and `qwen3:14b-q4_K_M` for chat
by default. Start Ollama and pull those models before running:

```shell
ollama pull nomic-embed-text
ollama pull qwen3:14b-q4_K_M
mvn compile
mvn exec:java -Dexec.mainClass=com.example.raglab.Main -Dexec.args="What is in these documents?"
```

`com.example.raglab.api.OllamaClient` exposes `embed(String text)`, which calls
`POST /api/embeddings` and returns a `double[]`, and `chat(String prompt)`,
which calls `POST /api/chat` with streaming disabled and returns the assistant
message content. Both methods throw `IOException` for HTTP or response errors
and `InterruptedException` if the request is interrupted.

`Main` loads documents recursively from the project-root `docs` directory,
creates an embedding for each document, and optionally sends the command-line
arguments as a chat question.