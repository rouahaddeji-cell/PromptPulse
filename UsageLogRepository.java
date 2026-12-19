package com.novastack.promptpulse.repository;

import com.novastack.promptpulse.model.UsageLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;

public interface UsageLogRepository extends JpaRepository<UsageLog, Long> {
    @Query("""
        select coalesce(sum(u.inputTokens + u.outputTokens), 0) from UsageLog u
        where u.engineer.id = :id and u.usedAt >= :start and u.usedAt < :end""")
    long sumTokens(@Param("id") Long engineerId, @Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}
