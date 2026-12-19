package com.novastack.promptpulse.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "engineers")
public class Engineer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "full_name", nullable = false)
    private String fullName;
    @Column(name = "team", nullable = false)
    private String team;
    @Column(name = "monthly_token_limit", nullable = false)
    private int monthlyTokenLimit;
    @Column(name = "active", nullable = false)
    private boolean active;
    @OneToMany(mappedBy = "engineer")
    private List<UsageLog> usageLogs = new ArrayList<>();
    @ManyToMany
    @JoinTable(name = "engineer_models",
        joinColumns = @JoinColumn(name = "engineer_id"),
        inverseJoinColumns = @JoinColumn(name = "model_id"))
    private Set<LlmModel> models = new HashSet<>();

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getTeam() { return team; }
    public void setTeam(String team) { this.team = team; }
    public int getMonthlyTokenLimit() { return monthlyTokenLimit; }
    public void setMonthlyTokenLimit(int monthlyTokenLimit) { this.monthlyTokenLimit = monthlyTokenLimit; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
