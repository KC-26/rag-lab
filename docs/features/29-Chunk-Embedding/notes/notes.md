# Chunk Embedding Notes

- `Main` indexes from the project-relative `docs/data` directory; run it with
  the project root as the working directory.
- The default chunker creates 500-character chunks with 50-character overlap.
- Embedding is sequential: each chunk makes an individual `OllamaClient.embed`
  request.
- The completion time includes document loading, chunk creation, and embedding
  requests. The list is held in memory while the application continues.
- A failed Ollama request interrupts indexing and prevents the successful
  completion log.
- End-to-end run indexed 439 chunks in 12.75 seconds using the configured local
  Ollama server and embedding model.
