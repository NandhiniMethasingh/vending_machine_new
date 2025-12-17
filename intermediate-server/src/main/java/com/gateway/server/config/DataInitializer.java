package com.gateway.server.config;

import com.gateway.server.entity.GatewayRoute;
import com.gateway.server.repository.GatewayRouteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final GatewayRouteRepository gatewayRouteRepository;

    @Bean
    CommandLineRunner init() {
        return args -> {
            log.info("Initializing sample gateway routes...");
            
            // Check if routes already exist
            if (gatewayRouteRepository.count() == 0) {
                // Create sample routes
                GatewayRoute googleRoute = GatewayRoute.builder()
                    .routeId("google-route")
                    .pathPattern("/google/**")
                    .targetUri("https://www.google.com")
                    .stripPrefixCount(1)
                    .enabled(true)
                    .build();
                
                GatewayRoute jsonRoute = GatewayRoute.builder()
                    .routeId("jsonplaceholder-route")
                    .pathPattern("/json/**")
                    .targetUri("https://jsonplaceholder.typicode.com")
                    .stripPrefixCount(1)
                    .enabled(true)
                    .build();
                
                GatewayRoute backendRoute = GatewayRoute.builder()
                    .routeId("backend-route")
                    .pathPattern("/api/v1/**")
                    .targetUri("http://localhost:8080")
                    .stripPrefixCount(0)
                    .enabled(true)
                    .build();
                
                // Save routes
                gatewayRouteRepository.save(googleRoute);
                gatewayRouteRepository.save(jsonRoute);
                gatewayRouteRepository.save(backendRoute);
                
                log.info("Created {} sample routes", 3);
            } else {
                log.info("Routes already exist in database, skipping initialization");
            }
        };
    }
}
