package com.novastack.promptpulse.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usage_logs")
public class UsageLog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false) @JoinColumn(name = "engineer_id")
    private Engineer engineer;
    @ManyToOne(optional = false) @JoinColumn(name = "model_id")
    private LlmModel model;
    @Column(name = "input_tokens", nullable = false)
    private int inputTokens;
    @Column(name = "output_tokens", nullable = false)
    private int outputTokens;
    @Column(name = "purpose", nullable = false)
    private String purpose;
    @Column(name = "used_at", nullable = false)
    private LocalDateTime usedAt;

    public Long getId() { return id; }
    public Engineer getEngineer() { return engineer; }
    public void setEngineer(Engineer engineer) { this.engineer = engineer; }
    public LlmModel getModel() { return model; }
    public void setModel(LlmModel model) { this.model = model; }
    public int getInputTokens() { return inputTokens; }
    public void setInputTokens(int inputTokens) { this.inputTokens = inputTokens; }
    public int getOutputTokens() { return outputTokens; }
    public void setOutputTokens(int outputTokens) { this.outputTokens = outputTokens; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public LocalDateTime getUsedAt() { return usedAt; }
    public void setUsedAt(LocalDateTime usedAt) { this.usedAt = usedAt; }
}
