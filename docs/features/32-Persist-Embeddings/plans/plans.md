# Persist Embeddings Plan

## Implemented

1. Store the index as `.raglab/index.json`.
2. Record SHA-256 content hashes per document.
3. Reuse unchanged document vectors and embed changed/new document chunks.
4. Invalidate reuse when model, chunk size, or overlap changes.
5. Atomically replace the cache after successful indexing.
6. Add tests proving reuse on the next load and re-embedding after content
   changes.

## Follow-up

- Add cache size/format migration handling if the persisted schema evolves.
- Consider storing source file metadata to avoid reading every document before
  deciding whether its content changed.
