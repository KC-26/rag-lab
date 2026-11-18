# Ollama Client Feature Specification

## Purpose

Provide a small Java client for embedding text and generating chat responses
using an Ollama server.

## Functional requirements

- `embed(String)` sends text to `POST /api/embeddings` and returns the response
  embedding as a `double[]`.
- `chat(String)` sends a non-streaming chat request to `POST /api/chat` and
  returns the assistant message content.
- The default server URL is `http://localhost:11434`.
- The default embedding and chat models are `nomic-embed-text` and
  `qwen3:14b-q4_K_M`, respectively.
- Callers can configure the server URL and both model names through the
  constructor.
- Reject null text arguments. Report non-success HTTP statuses and malformed or
  incomplete API responses with `IOException`.
- Propagate request interruption as `InterruptedException`.

## Non-functional requirements

- Use UTF-8 for request and response bodies.
- Do not embed application entry-point behavior in the API client.
