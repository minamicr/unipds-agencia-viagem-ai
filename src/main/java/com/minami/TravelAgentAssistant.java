package com.minami;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface TravelAgentAssistant {
    String chat(@MemoryId String userName,
                @UserMessage String userMessage);
}
