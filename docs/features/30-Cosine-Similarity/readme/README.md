# 30 - Cosine Similarity

`ChunkSearcher` embeds a question, scores the in-memory chunk embeddings with
cosine similarity, and returns the highest-scoring results. `Main` accepts a
question and prints the top three matching chunks with their scores.

The implementation is in `src/main/java/com/example/raglab/reader/search`.
