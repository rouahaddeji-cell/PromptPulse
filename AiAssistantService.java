package com.novastack.promptpulse.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.tool.ToolCallbackProvider;
import reactor.core.publisher.Flux;

@Service
public class AiAssistantService {
    private final ChatClient client;

    public AiAssistantService(ChatClient.Builder builder, SessionService sessions, ToolCallbackProvider tools) {
        this.client = builder
                .defaultSystem("You are the PromptPulse assistant. Never invent database usage figures: "
                        + "use the getMonthlyUsage tool.")
                .defaultAdvisors(SessionAdvisors.builder(sessions).build())
                .defaultTools(tools)
                .build();
    }

    public String ask(String question, String conversationId) {
        return prompt(question, conversationId).call().content();
    }

    public Flux<String> stream(String question, String conversationId) {
        return prompt(question, conversationId).stream().content();
    }

    private ChatClient.ChatClientRequestSpec prompt(String question, String id) {
        if (question == null || question.isBlank() || id == null || id.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "question and conversationId are required");
        return client.prompt().user(question).advisors(SessionAdvisors.session(id));
    }
}
