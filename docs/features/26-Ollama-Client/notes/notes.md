# Ollama Client Notes

- The Ollama server must be running and the configured models must be available
  locally before making requests.
- `embed` currently uses Ollama's `/api/embeddings` endpoint.
- `chat` disables streaming and sets the system message to request concise
  responses.
- The client does not own application startup or document-loading behavior.
