package com.vending.controller;

import com.vending.dto.VendRequestDto;
import com.vending.service.VendService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VendController {

    private final VendService vendService;

    public VendController(VendService vendService) {
        this.vendService = vendService;
    }

    @PostMapping("/api/v1/vend")
    public ResponseEntity<?> vend(
            @RequestParam String machine_id,
            @RequestBody List<VendRequestDto> items
    ) {
        System.out.println("=== VEND REQUEST RECEIVED ===");
        System.out.println("Machine ID: " + machine_id);
        System.out.println("Items: " + items);
        for (VendRequestDto item : items) {
            System.out.println("  - Slot: " + item.getSlotId() + ", Quantity: " + item.getQuantity());
        }
        System.out.println("==============================");
        
        boolean sent = vendService.sendToPi(machine_id, items);
        if (sent) {
            System.out.println("✅ Vend command sent successfully to machine: " + machine_id);
            return ResponseEntity.ok("Vend command sent to machine: " + machine_id);
        } else {
            System.out.println("❌ Machine not connected: " + machine_id);
            return ResponseEntity.badRequest().body("Machine not connected: " + machine_id);
        }
    }
}
