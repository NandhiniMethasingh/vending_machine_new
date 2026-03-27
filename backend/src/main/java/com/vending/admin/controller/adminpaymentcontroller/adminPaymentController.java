package com.vending.admin.controller.adminpaymentcontroller;



import com.vending.admin.dto.paymentdto.PaymentListDTO;
import com.vending.admin.service.paymentservice.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/payments")
public class adminPaymentController {

    @Autowired
    private PaymentService paymentService;

    @GetMapping
    public List<PaymentListDTO> getPayments() {
        return paymentService.getPayments();
    }
}
