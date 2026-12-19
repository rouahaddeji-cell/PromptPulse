package com.novastack.promptpulse.controller;

import org.springframework.web.bind.annotation.*;
import com.novastack.promptpulse.service.*;
import com.novastack.promptpulse.dto.*;
import java.util.List;

@RestController
@RequestMapping("/api/engineers")
public class EngineerController {
    private final EngineerService engineerService;

    public EngineerController(EngineerService engineerService) { this.engineerService = engineerService; }

    @GetMapping
    public List<EngineerResponse> all() { return engineerService.findAll(); }

    @GetMapping("/{id}/quota")
    public QuotaResponse quota(@PathVariable("id") Long id) { return engineerService.quota(id); }
}
