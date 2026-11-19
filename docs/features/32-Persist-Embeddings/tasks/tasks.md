# Persist Embeddings Tasks

## Completed

- [x] Persist chunk embeddings in a Jackson JSON cache.
- [x] Reload cached embeddings when source content and index configuration
  match.
- [x] Re-embed changed or new documents and omit removed documents.
- [x] Log newly embedded and reused counts.
- [x] Test cache reuse and changed-content detection.
- [x] Verify a second CLI startup makes zero document embedding requests.

## Outstanding

- [ ] Consider metadata-based document change detection if reading all files
  becomes a startup bottleneck.
