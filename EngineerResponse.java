package com.novastack.promptpulse.dto;


public record EngineerResponse(Long id, String fullName, String team, int monthlyTokenLimit, boolean active) {}
