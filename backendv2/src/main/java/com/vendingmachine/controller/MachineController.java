package com.vendingmachine.controller;

import com.vendingmachine.dto.ProductCatalogResponse;
import com.vendingmachine.service.ProductCatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/machines")
public class MachineController {

    @Autowired
    private ProductCatalogService productCatalogService;

    @GetMapping("/{machineId}/products")
    public ResponseEntity<ProductCatalogResponse> getMachineProducts(@PathVariable Integer machineId) {
        try {
            ProductCatalogResponse response = productCatalogService.getMachineProducts(machineId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
