# Document Loader Feature Plan

## Implemented

1. Model loaded content with the `Document(filename, text)` record.
2. Load a single file or recursively load files beneath a directory.
3. Decode text as UTF-8 and return results in stable path order.
4. Integrate the loader in `Main` using the project-relative `docs\data` path.

## Follow-up

- Decide whether to filter supported document formats; currently every regular
  file under the root is read as UTF-8 text.
- Add automated tests for single-file loading, recursive traversal, ordering,
  invalid paths, and read failures.
- Define how to handle binary or malformed UTF-8 input if such files enter the
  document directory.
