# 26 - Ollama Client

The Ollama client provides HTTP access to local Ollama embedding and chat APIs.
Its implementation is in `../../../src/main/java/com/example/raglab/api/OllamaClient.java`.

## Documents

- [Specification](specs/specs.md)
- [Plan](plans/plans.md)
- [Tasks](tasks/tasks.md)
- [Changelog](changelog/CHANGELOG.md)
- [Notes](notes/notes.md)

## Usage

Create an `OllamaClient` and call `embed(String)` or `chat(String)`. The default
configuration uses `http://localhost:11434`, `nomic-embed-text` for embeddings,
and `qwen3:14b-q4_K_M` for chat. A constructor is available to provide another
base URL or model names.
