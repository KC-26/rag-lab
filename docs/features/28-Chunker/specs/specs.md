# Chunker Feature Specification

## Purpose

Split loaded document text into stable, overlapping records suitable for later
embedding and retrieval.

## Data model

`Chunk` is a Java record with:

- `filename`: the source document filename.
- `index`: zero-based position of the chunk within that document.
- `text`: the chunk contents.

## Functional requirements

- `Chunker.chunk(Document)` returns chunks in source order.
- Defaults are 500 Java `String` characters per chunk and 50 characters of
  overlap.
- Chunk size and overlap can be configured. Chunk size must be positive;
  overlap must be non-negative and less than chunk size.
- Empty input produces no chunks.
- Non-empty input shorter than the chunk size produces one unchanged chunk.
- Chunks preserve the source filename and receive increasing zero-based indices.
