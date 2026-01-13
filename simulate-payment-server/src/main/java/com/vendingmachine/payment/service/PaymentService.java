package com.vendingmachine.payment.service;

import com.vendingmachine.payment.dto.PaymentRequest;
import com.vendingmachine.payment.dto.PaymentResponse;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

@Service
public class PaymentService {
    
    private final Map<String, PaymentResponse> paymentStore = new HashMap<>();
    private final Scanner scanner = new Scanner(System.in);
    
    public PaymentResponse processPayment(PaymentRequest request) {
        String paymentId = generatePaymentId();
        
        System.out.println("\n=== PAYMENT SIMULATION ===");
        System.out.println("Order ID: " + request.getOrderId());
        System.out.println("Amount: " + request.getAmount());
        
        System.out.println("\nPayment Options:");
        System.out.println("y - Accept payment (SUCCESS)");
        System.out.println("n - Reject payment (FAILED)");
        System.out.println("t - Timeout error");
        System.out.println("i - Insufficient funds");
        System.out.println("c - Card declined");
        System.out.println("s - Server error");
        System.out.print("Choose payment outcome: ");
        
        String choice = scanner.nextLine().toLowerCase().trim();
        
        PaymentResponse response = new PaymentResponse();
        response.setPaymentId(paymentId);
        response.setOrderId(request.getOrderId());
        
        switch (choice) {
            case "y":
                response.setSuccess(true);
                response.setMessage("Payment processed successfully");
                break;
                
            case "n":
                response.setSuccess(false);
                response.setMessage("Payment rejected by user");
                break;
                
            case "t":
                response.setSuccess(false);
                response.setMessage("Payment gateway timeout");
                break;
                
            case "i":
                response.setSuccess(false);
                response.setMessage("Insufficient funds in account");
                break;
                
            case "c":
                response.setSuccess(false);
                response.setMessage("Card declined by bank");
                break;
                
            case "s":
                response.setSuccess(false);
                response.setMessage("Payment gateway server error");
                break;
                
            default:
                response.setSuccess(false);
                response.setMessage("Invalid payment choice");
                break;
        }
        
        // Store payment response for status checking
        paymentStore.put(paymentId, response);
        
        System.out.println("Payment Result: " + (response.isSuccess() ? "SUCCESS" : "FAILED"));
        System.out.println("Message: " + response.getMessage());
        System.out.println("========================\n");
        
        return response;
    }
    
    public PaymentResponse getPaymentStatus(String paymentId) {
        PaymentResponse response = paymentStore.get(paymentId);
        if (response == null) {
            PaymentResponse notFound = new PaymentResponse();
            notFound.setSuccess(false);
            notFound.setMessage("Payment not found");
            notFound.setPaymentId(paymentId);
            notFound.setOrderId(null);
            return notFound;
        }
        return response;
    }
    
    private String generatePaymentId() {
        return "PAY_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().substring(0, 8);
    }
}
