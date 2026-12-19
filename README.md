# SmartIndustry AI - Microservice 2 : données (REST + MCP)

Port 9090. Spring Boot 4.2.1, Spring Data JPA, PostgreSQL, Spring AI MCP Server (Streamable HTTP).

## Lancer
    export DB_PASSWORD=<mot de passe PostgreSQL>
    ./mvnw spring-boot:run

## API REST (onglet Gestion)
/api/machines, /api/techniciens, /api/interventions, /api/pannes, /api/pieces

## Outils MCP (endpoint /mcp)
lister_machines, get_machine, derniere_intervention, historique_interventions,
historique_pannes, pannes_par_code_erreur, pieces_de_rechange, lister_techniciens