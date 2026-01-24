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

    @PostMapping("/vend")
    public ResponseEntity<?> vend(
            @RequestBody List<VendRequestDto> items
    ) {
        vendService.sendToPi(items);
        return ResponseEntity.ok("Vend command sent to machine");
    }
}
