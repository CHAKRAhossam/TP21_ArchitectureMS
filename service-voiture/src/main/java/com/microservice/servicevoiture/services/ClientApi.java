package com.microservice.servicevoiture.services;

import com.microservice.servicevoiture.entities.Client;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Service for inter-microservice communication
 * Uses WebClient for reactive HTTP calls to Client service
 * @author CHAKRA Hossam
 */
@Service
public class ClientApi {
    private final WebClient.Builder builder;

    /**
     * Constructor injection for WebClient builder
     * @param builder WebClient builder with load balancing support
     */
    public ClientApi(WebClient.Builder builder) {
        this.builder = builder;
    }

    public Client findClientById(Long id) {
        return builder.build()
                .get()
                .uri("http://SERVICE-CLIENT/api/client/" + id)
                .retrieve()
                .bodyToMono(Client.class)
                .block();
    }
}
