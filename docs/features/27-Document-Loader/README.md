# 27 - Document Loader

The document loader reads files from a path and represents each as a
`Document(filename, text)` record. Its implementation is in
`../../../src/main/java/com/example/raglab/loader`.

## Documents

- [Specification](specs/specs.md)
- [Plan](plans/plans.md)
- [Tasks](tasks/tasks.md)
- [Changelog](changelog/CHANGELOG.md)
- [Notes](notes/notes.md)

## Current application integration

`Main` loads from the project-relative `docs\data` directory, prints each
loaded document's filename, and sends an optional command-line question to
Ollama chat. Loading documents does not currently create embeddings.
