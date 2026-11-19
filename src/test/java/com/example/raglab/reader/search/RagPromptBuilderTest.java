package com.example.raglab.reader.search;

import com.example.raglab.reader.chunker.Chunk;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class RagPromptBuilderTest {
    @Test
    void promptIncludesGroundingInstructionContextQuestionAndUnknownPolicy() {
        SearchResult result = new SearchResult(
                new Chunk("source.md", 2, "The game takes place in a dark fantasy world."), 0.9);

        String prompt = RagPromptBuilder.build("Where does the game take place?", List.of(result));

        assertTrue(prompt.contains("using only the supplied document context"));
        assertTrue(prompt.contains("I don't know based on the provided documents."));
        assertTrue(prompt.contains("[Source: source.md | Chunk: 2]"));
        assertTrue(prompt.contains("The game takes place in a dark fantasy world."));
        assertTrue(prompt.contains("Where does the game take place?"));
    }
}
