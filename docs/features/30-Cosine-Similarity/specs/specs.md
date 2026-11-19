# Cosine Similarity Specification

## Functional requirements

- Compute cosine similarity for equal-length vectors without a third-party
  math library.
- Reject null vectors and vectors with differing dimensions.
- Return zero when either vector has zero magnitude.
- Search embeds the question once, scores every indexed chunk, and returns at
  most `k` results in descending score order.
- Reject negative `k`; return an empty result for `k == 0`.
- The CLI accepts a question and prints the top three chunks with filenames,
  chunk indices, scores, and text.
