package com.example.smartindustry_rag.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class IngestionService {

    private final VectorStore vectorStore;
    private final int chunkSize;

    public IngestionService(VectorStore vectorStore, @Value("${rag.chunk-size}") int chunkSize) {
        this.vectorStore = vectorStore;
        this.chunkSize = chunkSize;
    }

    public int ingest(Resource resource) {
        String filename = resource.getFilename();

        // 1. Lecture : un PDF donne un Document par page, un TXT un seul Document
        List<Document> documents = filename.toLowerCase().endsWith(".pdf")
                ? new PagePdfDocumentReader(resource).read()
                : new TextReader(resource).read();

        // 2. Métadonnées : nom du fichier et catégorie (pour afficher les sources et filtrer)
        List<Document> withMetadata = documents.stream().map(d -> {
            Map<String, Object> meta = new HashMap<>(d.getMetadata());
            meta.put("source", filename);
            meta.put("categorie", categorie(filename));
            return new Document(d.getText(), meta);
        }).toList();

        // 3. Découpage en chunks
        List<Document> chunks = TokenTextSplitter.builder()
                .withChunkSize(chunkSize)
                .build()
                .apply(withMetadata);

        // 4. Embeddings (calculés par Ollama) et stockage
        vectorStore.add(chunks);
        log.info("Indexé : {} -> {} chunks", filename, chunks.size());
        return chunks.size();
    }

    private String categorie(String filename) {
        String f = filename.toLowerCase();
        if (f.startsWith("manuel")) return "manuel";
        if (f.startsWith("codes")) return "codes_erreur";
        if (f.startsWith("procedures")) return "securite";
        if (f.startsWith("guide")) return "guide";
        return "autre";
    }
}