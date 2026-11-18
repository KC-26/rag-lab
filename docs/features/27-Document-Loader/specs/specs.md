# Document Loader Feature Specification

## Purpose

Read file contents from a supplied filesystem path into immutable document
records for use by the RAG application.

## Data model

`Document` is a Java record with:

- `filename`: the file name for a single-file load, or path relative to the
  supplied root for a directory load.
- `text`: the complete file content decoded as UTF-8.

## Functional requirements

- `DocumentLoader.load(Path)` accepts either a regular file or a directory.
- For a directory, recursively find regular files and load them in
  lexicographically sorted relative-path order.
- Return an immutable list of documents.
- Throw `NullPointerException` for a null path and `IOException` when the path
  is not a regular file or directory or file access fails.
- `Main` currently uses the project-relative `docs\data` directory.
