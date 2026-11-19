# Prompt and Response Plan

## Implemented

1. Build grounded prompts from the question and retrieved chunk records.
2. Ask the model to abstain when context does not support an answer.
3. Print the answer and distinct source filenames.
4. Add an interactive question loop that reuses the in-memory index.
5. Preserve one-shot command-line question support.

## Follow-up

- Judge answers against representative questions and refine retrieval or prompt
  instructions based on observed errors.
