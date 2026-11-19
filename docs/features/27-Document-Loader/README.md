# 27 - Document Loader

The document loader reads files into `Document(filename, text)` records. Its
implementation is in `src/main/java/com/example/raglab/reader/loader`.

## Documents

- [Specification](specs/specs.md)
- [Plan](plans/plans.md)
- [Tasks](tasks/tasks.md)
- [Changelog](changelog/CHANGELOG.md)
- [Notes](notes/notes.md)
- [Chunker feature](../28-Chunker/README.md)

## Current application integration

`Main` loads from the project-relative `docs\data` directory, prints each
loaded document's filename, and sends an optional command-line question to
Ollama chat.
