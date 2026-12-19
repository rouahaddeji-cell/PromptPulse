package com.novastack.promptpulse.controller;

import org.springframework.web.bind.annotation.*;
import com.novastack.promptpulse.service.*;
import com.novastack.promptpulse.dto.*;
import java.util.List;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/usages")
public class UsageController {
    private final UsageService usageService;

    public UsageController(UsageService usageService) { this.usageService = usageService; }

    @GetMapping
    public List<UsageResponse> all() { return usageService.getAllUsages(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsageResponse create(@RequestBody UsageRequest request) { return usageService.recordUsage(request); }
}
