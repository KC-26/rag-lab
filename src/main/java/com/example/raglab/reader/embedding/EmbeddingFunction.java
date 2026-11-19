package com.example.raglab.reader.embedding;

import java.io.IOException;

@FunctionalInterface
public interface EmbeddingFunction {
    double[] embed(String text) throws IOException, InterruptedException;
}
