package com.example.raglab;

import com.example.raglab.api.OllamaClient;
import com.example.raglab.loader.Document;
import com.example.raglab.loader.DocumentLoader;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public final class Main {
    private static final String DOCUMENT_PATH = "docs\\data";

    private Main() {
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        DocumentLoader documentLoader = new DocumentLoader();
        OllamaClient ollamaClient = new OllamaClient();
        List<Document> docs = documentLoader.load(Path.of(DOCUMENT_PATH));
        for (Document document : docs) {
            System.out.println(document.filename());
        }

        if (args.length > 0) {
            String question = String.join(" ", args);
            System.out.println("Chat response: " + ollamaClient.chat(question));
        }
    }
}
