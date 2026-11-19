# Chunk Embedding Tasks

## Completed

- [x] Add an in-memory record pairing a `Chunk` and its `double[]` embedding.
- [x] Load and chunk every document in `docs/data`.
- [x] Call `OllamaClient.embed` for every generated chunk.
- [x] Retain all chunk/vector pairs in memory.
- [x] Log the chunk count and elapsed indexing time after successful completion.
- [x] Run indexing against all documents in `docs/data`.

## Outstanding

- [ ] Add persistent storage or retrieval integration when required.
