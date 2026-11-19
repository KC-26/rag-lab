# Prompt and Response Notes

- The in-memory chunk index is built once on startup and reused for each
  question in the interactive loop.
- Each prompt includes up to five chunks, identified by filename and chunk
  index. Printed sources are distinct filenames among those retrieved chunks.
- Type `exit` or `quit` to leave the loop. EOF also ends the session cleanly.
- Run from the project root so `docs/data` resolves correctly.

## CLI evaluation

Ran five questions in one CLI session after indexing 439 chunks:

| Question | Answer judged | Source |
|---|---|---|
| What year was The Witcher 3 released? | 2015 | `02_the_witcher_3_wild_hunt.md` |
| Who is the protagonist of Ghost of Tsushima? | Jin Sakai | `08_ghost_of_tsushima.md` |
| Which studio developed Bloodborne? | FromSoftware, with Sony's Japan Studio | `09_bloodborne.md` |
| What is the setting of BioShock? | The underwater city of Rapture | `10_bioshock.md` |
| What year was Elden Ring released? | 2022 | `05_elden_ring.md` |

All five returned answers were supported by the cited document source.
