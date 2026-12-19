package com.novastack.promptpulse.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "llm_models")
public class LlmModel {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "provider", nullable = false)
    private String provider;
    @Column(name = "model_name", nullable = false)
    private String modelName;
    @Column(name = "active", nullable = false)
    private boolean active;
    @OneToMany(mappedBy = "model")
    private List<UsageLog> usageLogs = new ArrayList<>();
    @ManyToMany(mappedBy = "models")
    private Set<Engineer> engineers = new HashSet<>();

    public Long getId() { return id; }
    public String getProvider() { return provider; }
    public void setProvider(String provider) { this.provider = provider; }
    public String getModelName() { return modelName; }
    public void setModelName(String modelName) { this.modelName = modelName; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
