# 31 - Prompt and Response

The CLI retrieves relevant chunks for each question, builds a grounded prompt
from instructions, source-labeled context, and the question, then prints
Ollama's answer and the source filenames. Run without arguments for a
question/answer loop; enter `exit` or `quit` to stop.
