# 29 - Chunk Embedding

The application loads every document from `docs/data`, splits it with the
default chunker, calls `OllamaClient.embed` for each chunk, and retains each
`ChunkEmbedding(Chunk, double[])` in memory for the duration of the run.

The completion log reports the number of embedded chunks and total indexing
time. Embedding requires the local Ollama server and configured embedding model
to be available.
