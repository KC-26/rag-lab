# Chunk Embedding Specification

## Purpose

Create in-memory embeddings for every chunk in the configured document data
directory.

## Data model

`ChunkEmbedding` pairs a source `Chunk` with its embedding vector represented as
a `double[]`.

## Functional requirements

- Load documents recursively from `docs/data`.
- Chunk each document using the default `Chunker` configuration.
- Call `OllamaClient.embed(chunk.text())` once for every chunk.
- Retain every chunk and its vector in a list in memory.
- After successful indexing, log the number of indexed chunks and elapsed
  indexing time.
- Propagate loading, embedding, and interruption errors; do not report
  successful completion when indexing fails.
