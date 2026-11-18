# Ollama Client Feature Plan

## Implemented

1. Keep Ollama HTTP and JSON handling encapsulated in `api.OllamaClient`.
2. Provide embedding and chat operations with configurable endpoint and models.
3. Keep application orchestration in `com.example.raglab.Main`.

## Follow-up

- Add focused tests for valid responses, HTTP errors, malformed payloads, and
  request construction using a local or stub HTTP server.
- Keep any future Ollama endpoints behind this client rather than adding HTTP
  calls to the application entry point.
