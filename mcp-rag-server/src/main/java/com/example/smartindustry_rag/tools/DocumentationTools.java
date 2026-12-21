package com.example.smartindustry_rag.tools;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class DocumentationTools {

    private final VectorStore vectorStore;

    @Value("${rag.top-k}")
    private int topK;

    @Value("${rag.similarity-threshold}")
    private double similarityThreshold;

    @McpTool(name = "rechercher_documentation",
            description = """
            Recherche dans la documentation technique de maintenance : manuels des machines M01 à M04, \
            guide de maintenance préventive, procédures de sécurité et documentation des codes d'erreur. \
            À utiliser pour : 'comment réparer l'erreur E102 ?', 'procédure de maintenance de M01', \
            'consignes de sécurité', causes et diagnostic d'une panne, étapes d'un remplacement de pièce. \
            Ne sert PAS à lister les machines, techniciens ou pièces, ni à connaître l'historique des \
            interventions, les pannes passées, le statut ou le stock : ces données sont dans la base de données.""")
    public String rechercherDocumentation(
            @McpToolParam(description = "Question ou mots-clés à chercher dans la documentation, par exemple 'procédure erreur E102 surchauffe moteur'")
            String question) {

        List<Document> results = vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(question)
                        .topK(topK)
                        .similarityThreshold(similarityThreshold)
                        .build());

        // Logs pour régler le seuil : on voit le score de chaque extrait retenu
        log.info("Question RAG : '{}' (topK={}, seuil={}) -> {} résultat(s)",
                question, topK, similarityThreshold, results.size());
        results.forEach(d -> log.info("  score={} source={} page={}",
                d.getScore(),
                d.getMetadata().get("source"),
                d.getMetadata().get("page_number")));

        if (results.isEmpty()) {
            return "Aucun passage pertinent trouvé dans la documentation.";
        }

        return results.stream().map(d -> {
            String source = String.valueOf(d.getMetadata().getOrDefault("source", "inconnu"));
            Object page = d.getMetadata().get("page_number");
            String reference = (page != null) ? source + ", page " + page : source;
            return "[Source : " + reference + "]\n" + d.getText();
        }).collect(Collectors.joining("\n\n---\n\n"));
    }
}