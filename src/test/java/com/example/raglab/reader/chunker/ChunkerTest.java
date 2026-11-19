package com.example.raglab.reader.chunker;

import com.example.raglab.reader.loader.Document;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ChunkerTest {
    private final Chunker chunker = new Chunker();

    @Test
    void emptyTextProducesNoChunks() {
        List<Chunk> chunks = chunker.chunk(new Document("empty.txt", ""));

        assertEquals(List.of(), chunks);
    }

    @Test
    void textShorterThanChunkSizeProducesOneUnchangedChunk() {
        String text = "short document";

        List<Chunk> chunks = chunker.chunk(new Document("short.txt", text));

        assertEquals(1, chunks.size());
        assertEquals(new Chunk("short.txt", 0, text), chunks.getFirst());
    }

    @Test
    void consecutiveChunksShareConfiguredOverlap() {
        StringBuilder textBuilder = new StringBuilder(600);
        for (int i = 0; i < 600; i++) {
            textBuilder.append((char) (0x1000 + i));
        }
        String text = textBuilder.toString();

        List<Chunk> chunks = chunker.chunk(new Document("long.txt", text));

        assertEquals(2, chunks.size());
        assertEquals(500, chunks.get(0).text().length());
        assertEquals(150, chunks.get(1).text().length());
        assertEquals(chunks.get(0).text().substring(450), chunks.get(1).text().substring(0, 50));
        assertEquals("long.txt", chunks.get(1).filename());
        assertEquals(1, chunks.get(1).index());
    }
}
