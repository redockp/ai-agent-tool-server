package com.agenttools.tool;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tool_versions")
@Data
@NoArgsConstructor
public class ToolVersion {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tool_id", nullable = false)
    private Tool tool;

    @Column(nullable = false)
    private String version;       // e.g. "1.0.0", "2.1.3"

    @Column(name = "endpoint_url", nullable = false)
    private String endpointUrl;   // where to call this tool

    // JSON schema stored as text — defines what input the tool expects
    @Column(name = "input_schema", columnDefinition = "TEXT")
    private String inputSchema;

    // JSON schema stored as text — defines what output the tool returns
    @Column(name = "output_schema", columnDefinition = "TEXT")
    private String outputSchema;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
