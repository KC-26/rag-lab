# Cosine Similarity Plan

## Implemented

1. Add a hand-implemented cosine similarity calculation.
2. Add question embedding and top-k ranking over the in-memory chunk index.
3. Inject the embedding function so ranking can be tested without Ollama.
4. Update the CLI to display the top three matching chunks.
5. Add unit tests for identical vectors, orthogonal vectors, and result order.

## Follow-up

- Consider handling non-finite vector values explicitly if vector sources
  outside the Ollama client are introduced.
- Tune ranking behavior with representative user questions.
