# rag-lab

A small Java 21 Maven client for a local Ollama server.

The client uses `nomic-embed-text` for embeddings and `qwen3:14b-q4_K_M` for chat
by default. Start Ollama and pull those models before running:

```shell
ollama pull nomic-embed-text
ollama pull qwen3:14b-q4_K_M
mvn compile
mvn exec:java -Dexec.mainClass=com.example.raglab.Main
```

The CLI indexes `docs/data` once, then prompts for questions until `exit` or
`quit`. It retrieves relevant chunks, asks Ollama to answer only from that
context (and say when the context does not contain the answer), and prints the
answer with source filenames. To ask a single question without entering the
interactive loop, pass it as program arguments.

`com.example.raglab.api.OllamaClient` exposes `embed(String text)`, which calls
`POST /api/embeddings` and returns a `double[]`, and `chat(String prompt)`,
which calls `POST /api/chat` with streaming disabled and returns the assistant
message content. Both methods throw `IOException` for HTTP or response errors
and `InterruptedException` if the request is interrupted.

`Main` loads documents recursively from the project-root `docs/data` directory
and creates an embedding for each chunk before accepting questions.