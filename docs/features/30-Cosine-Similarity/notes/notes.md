# Cosine Similarity Notes

- Search uses the same Ollama embedding model for indexed chunks and the
  question.
- Cosine scores are sorted from highest to lowest; equal scores retain their
  original index order because the stream sort is stable.
- A zero-magnitude vector scores zero against any vector.
- The CLI indexes `docs/data` for each process run before searching, so its
  search index is in memory only and is not persisted between runs.
- Verified with the question "What are the key themes in Elden Ring?"; the CLI
  indexed 439 chunks and printed three ranked chunks with scores.
