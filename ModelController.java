package com.novastack.promptpulse.controller;

import org.springframework.web.bind.annotation.*;
import com.novastack.promptpulse.service.*;
import com.novastack.promptpulse.dto.*;
import java.util.List;

@RestController
@RequestMapping("/api/models")
public class ModelController {
    private final ModelService modelService;

    public ModelController(ModelService modelService) { this.modelService = modelService; }

    @GetMapping
    public List<ModelResponse> all() { return modelService.findAll(); }
}
