package com.agenttools.agent;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "agents")
@Data                   // Lombok: generates getters, setters, toString
@NoArgsConstructor      // Lombok: generates empty constructor
public class Agent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "api_key")
    private String apiKey;

    @Enumerated(EnumType.STRING)  // stores "ACTIVE"/"INACTIVE" as text in DB
    @Column(nullable = false)
    private AgentStatus status = AgentStatus.ACTIVE;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum AgentStatus {
        ACTIVE, INACTIVE, SUSPENDED
    }
}
