# 39 - Expose as Spring Boot App

The RAG application runs as a Spring Boot web service. Submit questions as JSON to `POST /ask` using the shape `{ "question": "..." }`. The response contains the generated answer and distinct source filenames. Blank or missing questions are rejected with HTTP 400.
