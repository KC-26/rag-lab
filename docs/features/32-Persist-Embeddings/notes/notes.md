# Persist Embeddings Notes

- The cache is written to `.raglab/index.json` relative to the process working
  directory; `.raglab/` is git-ignored.
- Document contents are SHA-256 hashed after UTF-8 loading. Files with the same
  relative filename and content reuse their chunk vectors.
- The cache also records the embedding model, chunk size, overlap, and format
  version. A model or chunk configuration change causes a full rebuild.
- Changed/new documents are embedded; deleted documents are omitted from the
  rewritten cache.
- The cache is atomically replaced where the filesystem supports atomic moves.
- Question embedding still makes an Ollama embedding request during search;
  cache reuse avoids calls for document chunks, not for new questions.
- Verified with the local corpus: the cold startup embedded 439 chunks in 5.39
  seconds; the next startup loaded all 439 chunks from 10 cached documents with
  0 newly embedded chunks in 0.48 seconds.
