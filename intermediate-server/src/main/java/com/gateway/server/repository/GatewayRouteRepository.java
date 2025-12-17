package com.gateway.server.repository;

import com.gateway.server.entity.GatewayRoute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GatewayRouteRepository extends JpaRepository<GatewayRoute, Long> {

    @Query("SELECT r FROM GatewayRoute r WHERE r.enabled = true")
    List<GatewayRoute> findAllEnabled();

    boolean existsByRouteId(String routeId);

    void deleteByRouteId(String routeId);
    
    Optional<GatewayRoute> findByRouteId(String routeId);
}
