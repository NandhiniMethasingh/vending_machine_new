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
        System.out.println("Amount: " + request.getAmount() + " " + request.getCurrency());
        System.out.println("Payment Method: " + request.getPaymentMethod());
        
        if (request.getCustomerEmail() != null) {
            System.out.println("Customer Email: " + request.getCustomerEmail());
        }
        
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
        response.setProcessedAt(java.time.LocalDateTime.now());
        response.setTransactionId("TXN_" + UUID.randomUUID().toString().substring(0, 8));
        
        switch (choice) {
            case "y":
                response.setSuccess(true);
                response.setStatus("SUCCESS");
                response.setMessage("Payment processed successfully");
                response.setGatewayResponse("APPROVED");
                break;
                
            case "n":
                response.setSuccess(false);
                response.setStatus("FAILED");
                response.setMessage("Payment rejected by user");
                response.setGatewayResponse("REJECTED");
                break;
                
            case "t":
                response.setSuccess(false);
                response.setStatus("TIMEOUT");
                response.setMessage("Payment gateway timeout");
                response.setGatewayResponse("TIMEOUT");
                break;
                
            case "i":
                response.setSuccess(false);
                response.setStatus("INSUFFICIENT_FUNDS");
                response.setMessage("Insufficient funds in account");
                response.setGatewayResponse("INSUFFICIENT_FUNDS");
                break;
                
            case "c":
                response.setSuccess(false);
                response.setStatus("CARD_DECLINED");
                response.setMessage("Card declined by bank");
                response.setGatewayResponse("DECLINED");
                break;
                
            case "s":
                response.setSuccess(false);
                response.setStatus("SERVER_ERROR");
                response.setMessage("Payment gateway server error");
                response.setGatewayResponse("SERVER_ERROR");
                break;
                
            default:
                response.setSuccess(false);
                response.setStatus("FAILED");
                response.setMessage("Invalid payment choice");
                response.setGatewayResponse("INVALID_CHOICE");
                break;
        }
        
        // Store payment response for status checking
        paymentStore.put(paymentId, response);
        
        System.out.println("Payment Result: " + response.getStatus());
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
            notFound.setStatus("NOT_FOUND");
            return notFound;
        }
        return response;
    }
    
    private String generatePaymentId() {
        return "PAY_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().substring(0, 8);
    }
}
