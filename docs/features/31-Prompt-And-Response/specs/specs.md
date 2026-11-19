# Prompt and Response Specification

## Functional requirements

- Construct the chat prompt from grounding instructions, retrieved chunks, and
  the user's question.
- Instruct the model to answer only from context and say it does not know when
  the context lacks the answer.
- Include source filename and chunk index alongside each context chunk.
- Print the model answer and the filenames of retrieved source documents.
- Support an interactive CLI loop for multiple questions after indexing once.
- Support a single-question CLI invocation when arguments are supplied.
