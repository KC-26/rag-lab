# Chunker Feature Tasks

## Completed

- [x] Add `Chunk(filename, index, text)` record.
- [x] Add configurable `Chunker` with 500/50 defaults.
- [x] Handle empty and shorter-than-chunk-size input.
- [x] Preserve source filename, order, and overlap across chunks.
- [x] Add JUnit tests for empty text, short text, and overlap correctness.
- [x] Record chunk-size experiment results in notes.

## Outstanding

- [ ] Integrate chunk generation into the application and embedding flow.
- [ ] Add retrieval-quality evaluation for representative chunk sizes.
