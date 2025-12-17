package com.gateway.server.controller;

import com.gateway.server.entity.GatewayRoute;
import com.gateway.server.repository.GatewayRouteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.event.RefreshRoutesEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/gateway")
@RequiredArgsConstructor
@Slf4j
public class RouteManagementController {

    private final GatewayRouteRepository gatewayRouteRepository;
    private final ApplicationEventPublisher gatewayEventPublisher;

    @PostMapping("/refresh")
    public ResponseEntity<Map<String, String>> refreshRoutes() {
        log.info("Triggering route refresh from database");
        gatewayEventPublisher.publishEvent(new RefreshRoutesEvent(this));
        return ResponseEntity.ok(Map.of("message", "Routes refreshed successfully"));
    }

    @GetMapping("/routes")
    public ResponseEntity<List<GatewayRoute>> getAllRoutes() {
        List<GatewayRoute> routes = gatewayRouteRepository.findAll();
        return ResponseEntity.ok(routes);
    }

    @PostMapping("/routes")
    public ResponseEntity<GatewayRoute> createRoute(@RequestBody GatewayRoute route) {
        log.info("Creating new route: {}", route.getRouteId());
        
        if (gatewayRouteRepository.existsByRouteId(route.getRouteId())) {
            return ResponseEntity.badRequest().build();
        }
        
        GatewayRoute saved = gatewayRouteRepository.save(route);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/routes/{id}")
    public ResponseEntity<GatewayRoute> updateRoute(
            @PathVariable Long id,
            @RequestBody GatewayRoute route) {
        log.info("Updating route with id: {}", id);
        
        if (!gatewayRouteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        
        route.setId(id);
        GatewayRoute updated = gatewayRouteRepository.save(route);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/routes/{id}")
    public ResponseEntity<Map<String, String>> deleteRoute(@PathVariable Long id) {
        log.info("Deleting route with id: {}", id);
        
        if (!gatewayRouteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        
        gatewayRouteRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Route deleted successfully"));
    }
}
