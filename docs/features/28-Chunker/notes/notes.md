# Chunker Notes

- Chunking operates on Java `String` character offsets, not tokens or bytes.
- The default 500-character chunks with 50-character overlap advance 450
  characters each. No padding is added to a short final chunk; empty text
  produces no chunks.
- The chunker is not yet connected to `Main` or document embedding.

## Chunk size experiment

Measured the 10 text files in the current `docs/data` corpus (195,950 Java
characters) by simulating each size/overlap pair:

| Chunk size | Overlap | Resulting chunks | Total characters across chunks |
|---:|---:|---:|---:|
| 250 | 25 | 874 | 217,550 |
| 500 | 50 | 439 | 217,400 |
| 1000 | 100 | 223 | 217,250 |

Smaller chunks create roughly twice as many retrieval units per halving of
chunk size, giving finer-grained matching at the cost of more records and
indexing overhead. Larger chunks reduce the number of records and carry more
context, but make retrieval less precise. All three tested settings add about
11% text due to overlap; the default 500/50 is a middle ground.
