# Expose as Spring Boot App Specification

## Functional requirements

- Start the RAG application as a Spring Boot web application.
- Load documents and initialize or reuse the embedding index during application startup.
- Expose `POST /ask` accepting a JSON object with a `question` string.
- Retrieve relevant chunks and request an answer from Ollama for each valid question.
- Return a JSON object containing the generated `answer` and distinct source filenames in `sources`.
- Reject missing or blank questions with HTTP 400.
