package com.example.service2;
 
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
 
@RestController
@RequestMapping("/api")
public class AggregatorController {
 
    // URL du Service 1 — en Kubernetes, on utilise le nom du Service
    @Value("${service1.url:http://service1-service}")
    private String service1Url;
 
    private final RestTemplate restTemplate = new RestTemplate();
 
    // GET /api/aggregate  →  appelle Service 1 et ajoute ses propres données
    @GetMapping("/aggregate")
    public Map<String, Object> aggregate() {
        // Appel vers Service 1
        Map response1 = restTemplate.getForObject(
            service1Url + "/api/hello",
            Map.class
        );
 
        // Résultat combiné
        return Map.of(
            "service2_message", "Données de Service 2",
            "service1_data", response1
        );
    }
 
    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "service2");
    }
}
