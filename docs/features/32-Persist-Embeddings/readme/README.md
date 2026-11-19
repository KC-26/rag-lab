# 32 - Persist Embeddings

The application stores its chunk embeddings in `.raglab/index.json` and reloads
them on startup. It hashes document contents to reuse unchanged document
embeddings and re-embeds changed or new documents. The local cache directory is
git-ignored.
