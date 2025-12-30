package com.gateway.server.controller;

import com.gateway.server.entity.GatewayRoute;
import com.gateway.server.repository.GatewayRouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    @Autowired
    private GatewayRouteRepository routeRepository;

    @GetMapping
    public ResponseEntity<List<GatewayRoute>> getAllRoutes() {
        List<GatewayRoute> routes = routeRepository.findAll();
        return ResponseEntity.ok(routes);
    }

    @GetMapping("/enabled")
    public ResponseEntity<List<GatewayRoute>> getEnabledRoutes() {
        List<GatewayRoute> routes = routeRepository.findAllEnabled();
        return ResponseEntity.ok(routes);
    }

    @GetMapping("/{routeId}")
    public ResponseEntity<GatewayRoute> getRouteById(@PathVariable String routeId) {
        Optional<GatewayRoute> route = routeRepository.findByRouteId(routeId);
        return route.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<GatewayRoute> createRoute(@Valid @RequestBody GatewayRoute route) {
        if (routeRepository.existsByRouteId(route.getRouteId())) {
            return ResponseEntity.badRequest().build();
        }
        GatewayRoute savedRoute = routeRepository.save(route);
        return ResponseEntity.ok(savedRoute);
    }

    @PutMapping("/{routeId}")
    public ResponseEntity<GatewayRoute> updateRoute(@PathVariable String routeId, 
                                                   @Valid @RequestBody GatewayRoute routeDetails) {
        Optional<GatewayRoute> optionalRoute = routeRepository.findByRouteId(routeId);
        if (!optionalRoute.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        GatewayRoute route = optionalRoute.get();
        route.setPathPattern(routeDetails.getPathPattern());
        route.setTargetUri(routeDetails.getTargetUri());
        route.setStripPrefixCount(routeDetails.getStripPrefixCount());
        route.setEnabled(routeDetails.isEnabled());
        route.setDescription(routeDetails.getDescription());
        route.setHttpMethod(routeDetails.getHttpMethod());

        GatewayRoute updatedRoute = routeRepository.save(route);
        return ResponseEntity.ok(updatedRoute);
    }

    @DeleteMapping("/{routeId}")
    public ResponseEntity<Void> deleteRoute(@PathVariable String routeId) {
        if (!routeRepository.existsByRouteId(routeId)) {
            return ResponseEntity.notFound().build();
        }
        routeRepository.deleteByRouteId(routeId);
        return ResponseEntity.ok().build();
    }
}
