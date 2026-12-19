package com.novastack.promptpulse.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.novastack.promptpulse.dto.ModelResponse;
import com.novastack.promptpulse.repository.LlmModelRepository;
import java.util.List;

@Service
public class ModelService {
    private final LlmModelRepository models;

    public ModelService(LlmModelRepository models) { this.models = models; }

    public List<ModelResponse> findAll() {
        return models.findAll().stream()
                .map(m -> new ModelResponse(m.getId(), m.getProvider(), m.getModelName(), m.isActive())).toList();
    }
}
