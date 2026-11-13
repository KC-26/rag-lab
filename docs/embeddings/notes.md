# Embeddings: what the numbers represent

## Setup
- Model: `nomic-embed-text`, pulled with `ollama pull nomic-embed-text`
- Endpoint: `POST http://localhost:11434/api/embeddings`
- Body: `{"model": "nomic-embed-text", "prompt": "<text>"}`
- Response: `{"embedding": [ ...768 floats... ]}`

## What I observed
- The vector length is 768, so every input text maps to a point in a
  768-dimensional space, regardless of how short or long the text is.
- Values are floats roughly in the range -3 to +3.
- The same input always returns the same vector.

## What the numbers represent
- The vector is a numeric encoding of the *meaning* of the text, learned
  by the model during training.
- No single dimension has a human-readable meaning (there is no
  "dimension 42 = code"). Meaning is spread across all 768 numbers.
- Texts with similar meaning produce vectors that point in similar
  directions, even if they share no words.
- You can't reconstruct the original text from the vector.

## How to use them
- Compare two vectors with cosine similarity: closer to 1 means more
  similar in meaning.
- Uses: semantic search, RAG retrieval, clustering, deduplication.
- Vectors from different models are not comparable. Don't mix them in
  one index.

## Experiment
- "What is a JNI bridge?" vs "How does Java call native C++ code?":
  similarity = <fill in>
- "What is a JNI bridge?" vs "Best way to cook paneer":
  similarity = <fill in>
- Conclusion: <what the scores show>