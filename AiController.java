package com.novastack.promptpulse.controller;

import org.springframework.web.bind.annotation.*;
import com.novastack.promptpulse.service.*;
import com.novastack.promptpulse.dto.*;
import org.springframework.http.MediaType;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/ai")
public class AiController {
    private final AiAssistantService aiAssistantService;

    public AiController(AiAssistantService aiAssistantService) { this.aiAssistantService = aiAssistantService; }

    @PostMapping("/ask")
    public AiAskResponse ask(@RequestBody AiAskRequest r) {
        return new AiAskResponse(aiAssistantService.ask(r.question(), r.conversationId()), r.conversationId());
    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestParam("question") String question,
                               @RequestParam("conversationId") String conversationId) {
        return aiAssistantService.stream(question, conversationId);
    }
}
