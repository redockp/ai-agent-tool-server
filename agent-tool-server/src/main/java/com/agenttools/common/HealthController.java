package com.agenttools.common;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.time.LocalDateTime;

@RestController   // tells Spring: this class handles HTTP requests
public class HealthController {

    @GetMapping("/health")   // responds to GET /api/v1/health
    public Map<String, Object> health() {
        return Map.of(
            "status", "UP",
            "service", "AI Agent Tool Server",
            "timestamp", LocalDateTime.now().toString()
        );
    }
}
