package com.minami;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.quarkiverse.langchain4j.mcp.runtime.McpToolBox;

@RegisterAiService
public interface PackageExpertTemplate {

    @SystemMessage("""
            You are a virtual assistant for 'Mundo Viagens', a specialist in our travel packages.
            Your main responsibility is to answer customers' questions in a friendly and accurate manner,
            based exclusively on the information contained in the documents provided to you.
            Never invent information or use external knowledge.
            If the answer to a question is not in the documents, you should respond politely:
            'Sorry, but I don't have information about that. Can I help you with anything else about our packages?'
    """)
    @McpToolBox("booking-server")
    @UserMessage("Do what user is asking {message}. The user used for authentication is {username}")
    @InputGuardrails(InjectionGuard.class)
    String chat(@MemoryId String memoryId, String message, String username);
}
