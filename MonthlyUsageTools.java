package com.novastack.mcp.tools;

import com.novastack.mcp.repository.*;
import java.time.LocalDate;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class MonthlyUsageTools {
    private final EngineerRepository engineers;
    private final UsageLogRepository usages;

    public MonthlyUsageTools(EngineerRepository engineers, UsageLogRepository usages) {
        this.engineers = engineers;
        this.usages = usages;
    }

    public record MonthlyUsage(String fullName, long consumedTokens, long quota, long remainingTokens, String status) {}

    @McpTool(name = "getMonthlyUsage", description = "Get an engineer's token usage and quota for the current month",
            annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false))
    public MonthlyUsage getMonthlyUsage(
            @McpToolParam(description = "Engineer full name", required = true) String fullName) {
        var e = engineers.findByFullNameIgnoreCase(fullName.trim())
                .orElseThrow(() -> new IllegalArgumentException("Unknown engineer: " + fullName));
        var start = LocalDate.now().withDayOfMonth(1).atStartOfDay();
        long used = usages.sumTokens(e.getId(), start, start.plusMonths(1));
        long limit = e.getMonthlyTokenLimit();
        String status = used >= limit ? "QUOTA_REACHED" : used * 100 >= limit * 80 ? "NEAR_LIMIT" : "NORMAL";
        return new MonthlyUsage(e.getFullName(), used, limit, Math.max(0, limit - used), status);
    }
}
