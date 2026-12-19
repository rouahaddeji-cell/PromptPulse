package com.novastack.promptpulse.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.novastack.promptpulse.dto.*;
import com.novastack.promptpulse.repository.*;
import java.time.*;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class EngineerService {
    private final EngineerRepository engineers;
    private final UsageLogRepository usages;

    public EngineerService(EngineerRepository engineers, UsageLogRepository usages) {
        this.engineers = engineers;
        this.usages = usages;
    }

    public List<EngineerResponse> findAll() {
        return engineers.findAll().stream().map(e -> new EngineerResponse(e.getId(), e.getFullName(),
                e.getTeam(), e.getMonthlyTokenLimit(), e.isActive())).toList();
    }

    public QuotaResponse quota(Long id) {
        var e = engineers.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Unknown engineer"));
        var start = LocalDate.now().withDayOfMonth(1).atStartOfDay();
        long used = usages.sumTokens(id, start, start.plusMonths(1));
        long limit = e.getMonthlyTokenLimit();
        double pct = limit == 0 ? 100 : used * 100.0 / limit;
        String status = pct >= 100 ? "QUOTA_REACHED" : pct >= 80 ? "NEAR_LIMIT" : "NORMAL";
        return new QuotaResponse(id, e.getFullName(), used, limit, Math.max(0, limit - used), pct, status);
    }
}
