# Chunker Feature Plan

## Implemented

1. Define `Chunk(filename, index, text)`.
2. Implement fixed-size chunking with configurable overlap under
   `reader/chunker`.
3. Use a 500-character size and 50-character overlap by default.
4. Add JUnit tests for empty input, short input, and overlap correctness.
5. Compare several settings against the current document corpus.

## Follow-up

- Integrate chunks into the embedding/retrieval application flow.
- Evaluate retrieval quality with representative queries before changing the
  default chunk size or overlap.
