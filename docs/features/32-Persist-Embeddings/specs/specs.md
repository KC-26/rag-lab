# Persist Embeddings Specification

## Functional requirements

- Serialize the in-memory chunk index to disk as JSON using Jackson.
- Reload matching cached chunk embeddings on application startup.
- Detect source changes by content hash and re-embed changed or new documents.
- Exclude removed documents from the refreshed index.
- Invalidate cached vectors when the embedding model or chunk configuration
  differs from the configuration used to create the cache.
- Write the cache through a temporary file and replace the old cache only after
  serialization completes.
- Report total chunks, newly embedded chunks, reused documents, and elapsed
  indexing time.
