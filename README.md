# SmartIndustry AI - Assistant intelligent de maintenance industrielle

Application web avec Agentic RAG : un agent IA choisit seul entre la base de données,
la documentation technique, les deux, ou une réponse directe.

## Architecture
| Dossier | Rôle | Port |
|---|---|---|
| `frontend/` | Interface (Chat IA + Gestion) | 3000 / 5173 / 4200 |
| `agent-client/` | Microservice 1 : agent (ChatClient, mémoire, client MCP) | 8080 |
| `mcp-data-server/` | Microservice 2 : REST CRUD + serveur MCP (PostgreSQL) | 9090 |
| `mcp-rag-server/` | Microservice 3 : serveur MCP RAG (documents) | 9091 |

## Ordre de lancement
1. Ollama (embeddings `nomic-embed-text`) et PostgreSQL
2. `mcp-data-server` (9090)
3. `mcp-rag-server` (9091)
4. `agent-client` (8080)
5. `frontend`

Les secrets (mot de passe BD, clé API) se passent par variables d'environnement.

## Avancement
- [x] Microservice 2 : REST + MCP
- [ ] Microservice 3 : RAG
- [ ] Microservice 1 : agent
- [ ] Frontend