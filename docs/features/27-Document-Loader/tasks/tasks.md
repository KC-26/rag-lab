# Document Loader Feature Tasks

## Completed

- [x] Add the `Document(filename, text)` record.
- [x] Add `DocumentLoader.load(Path)`.
- [x] Support file and recursive directory loading.
- [x] Read file contents as UTF-8.
- [x] Sort directory results by relative path and return an immutable list.
- [x] Connect the loader to `Main` with `docs\data` as the configured root.
- [x] Move loader files into `reader/loader`.

## Outstanding

- [ ] Add automated tests for loader traversal, sorting, invalid paths, and I/O
  errors.
- [ ] Decide whether to restrict files to specific text/document extensions.
