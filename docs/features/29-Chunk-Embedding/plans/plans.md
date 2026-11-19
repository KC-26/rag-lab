# Chunk Embedding Plan

## Implemented

1. Load documents from `docs/data`.
2. Generate default 500-character chunks with 50-character overlap.
3. Embed each chunk sequentially through `OllamaClient`.
4. Keep each `ChunkEmbedding` pair in an in-memory list.
5. Log the completed chunk count and elapsed time.

## Follow-up

- Persist vectors or pass the list to a retrieval/indexing component when those
  features are added.
- Consider batching or bounded concurrency only after measuring the current
  sequential implementation.
