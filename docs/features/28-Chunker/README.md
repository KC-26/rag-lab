# 28 - Chunker

The chunker splits a document into overlapping text chunks represented by
`Chunk(filename, index, text)`. Its implementation is in
`src/main/java/com/example/raglab/reader/chunker`.

## Documents

- [Specification](specs/specs.md)
- [Plan](plans/plans.md)
- [Tasks](tasks/tasks.md)
- [Changelog](changelog/CHANGELOG.md)
- [Notes](notes/notes.md)

The default size is 500 Java characters with 50 characters of overlap. The
chunker is currently not wired into `Main`.
