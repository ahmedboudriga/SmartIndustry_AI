package com.example.smartindustry_rag.config;

import com.example.smartindustry_rag.service.IngestionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DocumentLoader implements CommandLineRunner {

    private final IngestionService ingestionService;

    @Override
    public void run(String... args) throws Exception {
        Resource[] files = new PathMatchingResourcePatternResolver().getResources("classpath:docs/*");
        int total = 0;
        for (Resource file : files) {
            total += ingestionService.ingest(file);
        }
        log.info("Ingestion terminée : {} fichiers, {} chunks", files.length, total);
    }
}