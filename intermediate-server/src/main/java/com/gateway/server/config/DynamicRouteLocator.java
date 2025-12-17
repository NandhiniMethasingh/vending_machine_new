package com.gateway.server.config;

import com.gateway.server.entity.GatewayRoute;
import com.gateway.server.repository.GatewayRouteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DynamicRouteLocator {

    private final GatewayRouteRepository gatewayRouteRepository;

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("health-check", r -> r.path("/actuator/**")
                .uri("http://localhost:8080"))
            .route("h2-console", r -> r.path("/h2-console/**")
                .uri("http://localhost:8080"))
            .route("mock-backend", r -> r.path("/mock/backend/**")
                .uri("http://localhost:8080"))
            .build();
    }
}
