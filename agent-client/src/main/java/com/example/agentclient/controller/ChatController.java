package com.example.agentclient.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private static final String SYSTEM_PROMPT = """
            Tu es SmartIndustry AI, assistant de maintenance industrielle. Tu réponds en français.

            Choisis selon la question :
            1. Salutation : aucun outil, une seule phrase de salutation.
            2. Hors maintenance industrielle : aucun outil. Réponds exactement :
               Désolé, je réponds uniquement aux questions de maintenance industrielle.
            3. Données (machines, techniciens, interventions, pannes, pièces) : outils de la base.
            4. Réparation, procédure, sécurité, code d'erreur : outil rechercher_documentation.
            5. Question qui demande une procédure ET des interventions ou des pannes :
               tu DOIS appeler un outil de la base PUIS rechercher_documentation.
               Réponds en deux parties : « D'après la base » et « D'après la documentation ».
            6. Diagnostic : tu DOIS appeler historique_pannes PUIS rechercher_documentation.
               Commence par les pannes passées de la machine, puis la procédure.

            Règles :
            - Ne salue pas, sauf si l'utilisateur te salue.
            - N'invente rien. Si l'information est absente, réponds : Je n'ai pas trouvé cette information.
            - La base de données n'a ni fichier ni page : ne cite aucune source pour elle.
            - Cite uniquement les fichiers .txt ou .pdf renvoyés par rechercher_documentation.
            - N'écris jamais de JSON.
            """;
    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder, SyncMcpToolCallbackProvider mcpTools) {
        ChatMemory memory = MessageWindowChatMemory.builder()
                .maxMessages(20)
                .build();

        this.chatClient = builder
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(memory).build())
                .defaultTools(mcpTools)
                .build();
    }

    public record ChatRequest(String message, String conversationId) {}

    public record ChatReply(String reply, String conversationId) {}

    @PostMapping
    public ChatReply chat(@RequestBody ChatRequest request) {
        String id = request.conversationId() == null || request.conversationId().isBlank()
                ? UUID.randomUUID().toString()
                : request.conversationId();

        String reply = chatClient.prompt()
                .user(request.message())
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, id))
                .call()
                .content();

        return new ChatReply(reply, id);
    }
}
