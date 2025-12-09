package com.vending.intermediate.controllers;

import com.vending.intermediate.dtos.AddToCartRequestDTO;
import com.vending.intermediate.dtos.CheckoutRequestDTO;
import com.vending.intermediate.services.VendingProxyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/v1")
public class VendingProxyController {

    private final VendingProxyService vendingProxyService;

    public VendingProxyController(VendingProxyService vendingProxyService) {
        this.vendingProxyService = vendingProxyService;
    }

    @GetMapping("/machines/{machineSecret}/inventory")
    public ResponseEntity<List<Map<String, Object>>> getMachineInventory(@PathVariable String machineSecret) {
        List<Map<String, Object>> inventory = vendingProxyService.getMachineInventory(machineSecret);
        return ResponseEntity.ok(inventory);
    }

    @GetMapping("/cart")
    public ResponseEntity<Map<String, Object>> getCart(@RequestParam String machineSecret,
                                                        @RequestHeader("Authorization") String authHeader) {
        Map<String, Object> cart = vendingProxyService.getCart(machineSecret, authHeader);
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/cart/add")
    public ResponseEntity<Map<String, Object>> addToCart(@RequestParam String machineSecret,
                                                         @RequestBody AddToCartRequestDTO request,
                                                         @RequestHeader("Authorization") String authHeader) {
        Map<String, Object> cart = vendingProxyService.addToCart(machineSecret, request, authHeader);
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/checkout")
    public ResponseEntity<Map<String, Object>> checkout(@RequestBody CheckoutRequestDTO request,
                                                         @RequestHeader("Authorization") String authHeader) {
        Map<String, Object> order = vendingProxyService.checkout(request, authHeader);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/dispense/machine/{machineId}/pending")
    public ResponseEntity<List<Map<String, Object>>> getPendingDispenseInstructions(@PathVariable UUID machineId) {
        List<Map<String, Object>> instructions = vendingProxyService.getPendingDispenseInstructions(machineId);
        return ResponseEntity.ok(instructions);
    }

    @PostMapping("/dispense/status")
    public ResponseEntity<Void> updateDispenseStatus(@RequestBody Map<String, Object> update) {
        vendingProxyService.updateDispenseStatus(update);
        return ResponseEntity.ok().build();
    }
}
