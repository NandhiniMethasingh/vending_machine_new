package com.vending.controller;

import com.vending.dto.VendRequestDto;
import com.vending.service.VendService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class VendController {

    private final VendService vendService;
    private Object result;

    public VendController(VendService vendService) {
        this.vendService = vendService;
    }

    @PostMapping("/api/v1/vend")
    public ResponseEntity<?> vend(
            @RequestParam String machine_id,
            @RequestParam Integer orderId,
            @RequestBody List<VendRequestDto> items
    ) {
        System.out.println("=== VEND REQUEST RECEIVED ===");
        System.out.println("Machine ID: " + machine_id);
        System.out.println("Items: " + items);
        for (VendRequestDto item : items) {
            System.out.println("  - Slot: " + item.getSlotId() + ", Quantity: " + item.getQuantity());
        }
        System.out.println("==============================");
        
        boolean sent = vendService.sendToPi(machine_id,orderId, items);
        if (sent) {
            System.out.println("✅ Vend command sent successfully to machine: " + machine_id);
            return ResponseEntity.ok("Vend command sent to machine: " + machine_id);
             //return ResponseEntity.ok(
        //Map.of(
    //         "success", result,
    //         "message", "Vend + Fulfillment successful"
    //     )
    // );

        } else {
            System.out.println("❌ Machine not connected: " + machine_id);
            return ResponseEntity.badRequest().body("Machine not connected: " + machine_id);
        }
    }
}
