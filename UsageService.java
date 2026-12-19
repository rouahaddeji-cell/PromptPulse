package com.novastack.promptpulse.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.novastack.promptpulse.dto.*;
import com.novastack.promptpulse.model.UsageLog;
import com.novastack.promptpulse.repository.*;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsageService {
    private final EngineerRepository engineers;
    private final LlmModelRepository models;
    private final UsageLogRepository usages;

    public UsageService(EngineerRepository engineers, LlmModelRepository models, UsageLogRepository usages) {
        this.engineers = engineers;
        this.models = models;
        this.usages = usages;
    }

    @Transactional(readOnly = true)
    public List<UsageResponse> getAllUsages() {
        return usages.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional
    public UsageResponse recordUsage(UsageRequest r) {
        if (r.engineerId() == null || r.modelId() == null || r.inputTokens() == null || r.outputTokens() == null
                || r.inputTokens() < 0 || r.outputTokens() < 0 || r.purpose() == null || r.purpose().isBlank())
            throw error(HttpStatus.BAD_REQUEST, "Invalid input");
        var engineer = engineers.findById(r.engineerId())
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Unknown engineer"));
        var model = models.findById(r.modelId())
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Unknown model"));
        if (!engineer.isActive() || !model.isActive())
            throw error(HttpStatus.BAD_REQUEST, "Inactive engineer or model");
        var log = new UsageLog();
        log.setEngineer(engineer);
        log.setModel(model);
        log.setInputTokens(r.inputTokens());
        log.setOutputTokens(r.outputTokens());
        log.setPurpose(r.purpose());
        log.setUsedAt(LocalDateTime.now());
        return toResponse(usages.save(log));
    }

    private UsageResponse toResponse(UsageLog u) {
        return new UsageResponse(u.getId(), u.getEngineer().getFullName(), u.getModel().getModelName(),
                u.getInputTokens(), u.getOutputTokens(), u.getPurpose(), u.getUsedAt());
    }

    private ResponseStatusException error(HttpStatus status, String message) {
        return new ResponseStatusException(status, message);
    }
}
