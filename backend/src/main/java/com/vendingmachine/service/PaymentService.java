package com.vendingmachine.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vendingmachine.dto.PaymentInitiateRequest;
import com.vendingmachine.dto.PaymentInitiateResponse;
import com.vendingmachine.dto.PaymentVerifyResponse;
import com.vendingmachine.dto.PaymentFinalizeRequest;
import com.vendingmachine.dto.RefundRequest;
import com.vendingmachine.entity.CartItem;
import com.vendingmachine.entity.Order;
import com.vendingmachine.entity.Payment;
import com.vendingmachine.entity.InventoryReservation;
import com.vendingmachine.entity.PaymentAuditLog;
import com.vendingmachine.repository.PaymentRepository;
import com.vendingmachine.repository.InventoryReservationRepository;
import com.vendingmachine.repository.PaymentAuditLogRepository;
import com.vendingmachine.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(PaymentService.class);
    
    private final PaymentRepository paymentRepository;
    private final InventoryReservationRepository reservationRepository;
    private final PaymentAuditLogRepository auditLogRepository;
    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final RestTemplate restTemplate;

    public PaymentService(PaymentRepository paymentRepository,
                          InventoryReservationRepository reservationRepository,
                          PaymentAuditLogRepository auditLogRepository,
                          OrderRepository orderRepository,
                          CartService cartService,
                          RestTemplate restTemplate) {
        this.paymentRepository = paymentRepository;
        this.reservationRepository = reservationRepository;
        this.auditLogRepository = auditLogRepository;
        this.orderRepository = orderRepository;
        this.cartService = cartService;
        this.restTemplate = restTemplate;
    }
    
    @Value("${payment.gateway.url}")
    private String paymentGatewayUrl;
    
    @Value("${payment.gateway.api-key}")
    private String apiKey;
    
    @Value("${payment.reservation.timeout.minutes:15}")
    private int reservationTimeoutMinutes;
    
    /**
     * Initiates a payment process
     * @param request Payment initiation request
     * @return Payment initiation response
     */
    @Transactional
    public PaymentInitiateResponse initiatePayment(PaymentInitiateRequest request) {
        // 1. Validate request and user authentication
        validateInitiateRequest(request);
        
        // 2. Check for idempotency
        if (request.getIdempotencyKey() != null) {
            Optional<Payment> existingPayment = paymentRepository.findByIdempotencyKey(request.getIdempotencyKey());
            if (existingPayment.isPresent()) {
                return createInitiateResponse(existingPayment.get());
            }
        }
        
        // 3. Reserve inventory
        InventoryReservation reservation = reserveInventory(request);

        // 4. Create order record (minimal) and link to payment
        Order order = createOrderRecord(request);
        
        // 5. Create payment record
        Payment payment = createPaymentRecord(request, reservation, order);
        
        // 6. Log the initiation
        logPaymentAction(payment, "PAYMENT_INITIATED", "Payment initiated successfully");
        
        return createInitiateResponse(payment);
    }
    
    /**
     * Verifies the status of a payment
     * @param paymentId ID of the payment to verify
     * @return Payment verification response
     */
    @Transactional
    public PaymentVerifyResponse verifyPayment(String paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
            .orElseThrow(() -> new RuntimeException("Payment not found"));
            
        // If payment is already in terminal state, return current status
        if (isTerminalState(payment.getStatus())) {
            return createVerifyResponse(payment);
        }
        
        // For non-terminal states, check with payment gateway
        return checkPaymentStatusWithGateway(payment);
    }
    
    /**
     * Finalizes a payment
     * @param request Payment finalization request
     * @return Payment verification response
     */
    @Transactional
    public PaymentVerifyResponse finalizePayment(PaymentFinalizeRequest request) {
        Payment payment = paymentRepository.findById(request.getPaymentId())
            .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (request.getGatewayPaymentId() != null) {
            payment.setGatewayPaymentId(request.getGatewayPaymentId());
        }
        if (request.getGatewayResponse() != null) {
            payment.setGatewayResponse(request.getGatewayResponse());
        }

        // Best-effort: re-verify against gateway and persist current state.
        PaymentVerifyResponse verified = checkPaymentStatusWithGateway(payment);
        paymentRepository.save(payment);
        return verified;
    }
    
    /**
     * Processes a refund
     * @param request Refund request
     * @return Payment verification response
     */
    @Transactional
    public PaymentVerifyResponse processRefund(RefundRequest request) {
        throw new UnsupportedOperationException("Refund not implemented yet");
    }
    
    /**
     * Retries a failed payment
     * @param paymentId ID of the payment to retry
     * @return Payment verification response
     */
    @Transactional
    public PaymentVerifyResponse retryPayment(String paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
            .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (isTerminalState(payment.getStatus())) {
            throw new RuntimeException("Retry not allowed");
        }

        // Re-run the gateway processing call.
        return checkPaymentStatusWithGateway(payment);
    }
    
    // Private helper methods will be implemented in the next part
    
    private void validateInitiateRequest(PaymentInitiateRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Payment request cannot be null");
        }
        
        if (request.getCartId() == null) {
            throw new IllegalArgumentException("Cart ID is required");
        }
        
        if (request.getSessionId() == null || request.getSessionId().trim().isEmpty()) {
            throw new IllegalArgumentException("Session ID is required");
        }
        
        if (request.getPaymentMethod() == null || request.getPaymentMethod().trim().isEmpty()) {
            throw new IllegalArgumentException("Payment method is required");
        }
        
        // Validate payment method is supported
        if (!isValidPaymentMethod(request.getPaymentMethod())) {
            throw new IllegalArgumentException("Unsupported payment method: " + request.getPaymentMethod());
        }
        
        // Additional validation can be added here based on payment method
    }
    
    private boolean isValidPaymentMethod(String paymentMethod) {
        // In a real implementation, this would check against a list of supported payment methods
        // For now, we'll just check for common methods
        return List.of("UPI", "CREDIT_CARD", "DEBIT_CARD", "NET_BANKING").contains(paymentMethod);
    }
    
    @Transactional
    protected InventoryReservation reserveInventory(PaymentInitiateRequest request) {
        // Minimal reservation record so flow can be tested end-to-end.
        // Proper slot-level reservation will be implemented in OrderService/Inventory reservation milestone.
        InventoryReservation reservation = new InventoryReservation();
        reservation.setId(UUID.randomUUID().toString());
        reservation.setMachineId(getMachineIdFromSession(request.getSessionId()));
        reservation.setSlotId(0L);
        reservation.setItemId(0L);
        reservation.setQuantity(0);
        reservation.setStatus("RESERVED");
        reservation.setExpiresAt(LocalDateTime.now().plusMinutes(reservationTimeoutMinutes));
        return reservationRepository.save(reservation);
    }
    
    private Order createOrderRecord(PaymentInitiateRequest request) {
        var cart = cartService.getCartBySession(request.getSessionId());

        Order order = new Order();
        order.setSessionId(request.getSessionId());
        order.setMachineId(getMachineIdFromSession(request.getSessionId()).intValue());
        order.setCartId(request.getCartId());
        order.setPaidStatus(0);
        order.setTotalQuantity(cart.getTotalPieces());
        order.setTotalAmount(cart.getTotalAmount());
        // Simple lifecycle statuses for now (not code_list driven)
        // 1=CREATED, 2=PAID, 3=PAYMENT_FAILED
        order.setStatus(1);
        return orderRepository.save(order);
    }
    
    private PaymentInitiateResponse createInitiateResponse(Payment payment) {
        PaymentInitiateResponse response = new PaymentInitiateResponse();
        response.setPaymentId(payment.getId().toString());
        response.setOrderId(payment.getOrderId().toString());
        response.setReservationId(payment.getReservationId());
        response.setAmount(payment.getTotalAmount());
        response.setCurrency("INR");
        response.setStatus(getStatusString(payment.getStatus()));
        response.setPaymentMethod(getPaymentMethodString(payment.getPaymentMode()));
        response.setInitiatedAt(payment.getCreatedAt());
        response.setExpiresAt(payment.getNextRetryAt());
        response.setMessage("Payment initiated successfully");
        return response;
    }
    
    private PaymentVerifyResponse createVerifyResponse(Payment payment) {
        PaymentVerifyResponse response = new PaymentVerifyResponse();
        response.setPaymentId(payment.getId().toString());
        response.setGatewayPaymentId(payment.getGatewayPaymentId());
        response.setStatus(getStatusString(payment.getStatus()));
        response.setGatewayStatus("VERIFIED"); // Placeholder since gatewayStatus field doesn't exist
        response.setAmount(payment.getTotalAmount());
        response.setCurrency("INR");
        response.setTransactionId(payment.getTransactionReference());
        response.setFailureReason(payment.getFailureReason());
        response.setRetryCount(payment.getRetryCount());
        response.setLastVerifiedAt(LocalDateTime.now());
        return response;
    }
    
    private boolean isTerminalState(Integer status) {
        if (status == null) return false;
        return List.of(49, 51, 52, 53).contains(status); // SUCCESS, CANCELLED, FAILED, REFUNDED
    }
    
    private PaymentVerifyResponse checkPaymentStatusWithGateway(Payment payment) {
        try {
            // Call payment gateway simulator to process payment.
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + apiKey);

            Map<String, Object> request = new HashMap<>();
            request.put("orderId", payment.getId());
            request.put("amount", payment.getTotalAmount());
            request.put("currency", "INR");
            request.put("paymentMethod", getPaymentMethodString(payment.getPaymentMode()));
            request.put("description", "Vending Machine Payment");
            
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);
            
            ResponseEntity<Map> response = restTemplate.postForEntity(
                paymentGatewayUrl + "/process", 
                entity, 
                Map.class);
            
            // Process the response and update payment status
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                Map<String, Object> responseBody = response.getBody();
                String status = (String) responseBody.get("status");
                Object gatewayPaymentId = responseBody.get("paymentId");
                Object txnId = responseBody.get("transactionId");
                Object message = responseBody.get("message");
                
                // Set gateway response instead of gateway status
                payment.setGatewayResponse(status != null ? status.toString() : "UNKNOWN");
                if (gatewayPaymentId != null) {
                    payment.setGatewayPaymentId(String.valueOf(gatewayPaymentId));
                }
                if (txnId != null) {
                    payment.setTransactionReference(String.valueOf(txnId));
                }
                
                if ("SUCCESS".equalsIgnoreCase(status)) {
                    payment.setStatus(49); // SUCCESS status
                } else {
                    payment.setStatus(52); // FAILED status
                    payment.setFailureReason(message != null ? String.valueOf(message) : "FAILED");
                }
                
                payment = paymentRepository.save(payment);
                updateOrderForPaymentOutcome(payment);
                logPaymentAction(payment, "PAYMENT_VERIFIED", "Payment status verified: " + status);
            }
            
            return createVerifyResponse(payment);
            
        } catch (Exception e) {
            log.error("Error processing payment with gateway: {}", payment.getId(), e);
            // If we can't verify, return the last known state
            return createVerifyResponse(payment);
        }
    }

    private void updateOrderForPaymentOutcome(Payment payment) {
        if (payment.getOrderId() == null) {
            return;
        }

        orderRepository.findById(payment.getOrderId()).ifPresent(order -> {
            if (payment.getStatus() != null && payment.getStatus().equals(49)) { // SUCCESS
                order.setPaidStatus(1);
                order.setStatus(2);
            } else if (payment.getStatus() != null && payment.getStatus().equals(52)) { // FAILED
                order.setPaidStatus(0);
                order.setStatus(3);
            }

            if (payment.getGatewayPaymentId() != null && !payment.getGatewayPaymentId().trim().isEmpty()) {
                order.setPaymentReference(payment.getGatewayPaymentId());
            } else if (payment.getTransactionReference() != null && !payment.getTransactionReference().trim().isEmpty()) {
                order.setPaymentReference(payment.getTransactionReference());
            } else {
                order.setPaymentReference(payment.getId().toString());
            }

            orderRepository.save(order);
        });
    }
    
    private void logPaymentAction(Payment payment, String action, String message) {
        PaymentAuditLog log = new PaymentAuditLog();
        log.setPaymentId(payment.getId().toString());
        log.setAction(action);
        log.setStatus(getStatusString(payment.getStatus()));
        log.setMessage(message);
        log.setCreatedBy(getCurrentUserId() != null ? String.valueOf(getCurrentUserId()) : "SYSTEM");
        
        // Add additional context as JSON
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("amount", payment.getTotalAmount());
        metadata.put("currency", "INR");
        metadata.put("paymentMethod", getPaymentMethodString(payment.getPaymentMode()));
        
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            log.setMetadata(objectMapper.writeValueAsString(metadata));
        } catch (Exception e) {
            log.setMetadata("{\"error\":\"Failed to serialize metadata\"}");
        }
        
        auditLogRepository.save(log);
    }
    
    private String getStatusString(Integer status) {
        if (status == null) return "UNKNOWN";
        switch (status) {
            case 49: return "SUCCESS";
            case 50: return "PENDING";
            case 51: return "CANCELLED";
            case 52: return "FAILED";
            case 53: return "REFUNDED";
            case 57: return "CREATED";
            case 58: return "INITIATED";
            case 59: return "TIMEOUT";
            default: return "UNKNOWN";
        }
    }
    
    private String getPaymentMethodString(Integer paymentMode) {
        if (paymentMode == null) return "UNKNOWN";
        switch (paymentMode) {
            case 54: return "UPI";
            case 55: return "NETBANKING";
            case 56: return "CARD";
            default: return "UNKNOWN";
        }
    }
    
    private Integer getPaymentModeCode(String paymentMethod) {
        if (paymentMethod == null) return 55; // Default to NETBANKING
        switch (paymentMethod.toUpperCase()) {
            case "UPI": return 54;
            case "NETBANKING": case "NET_BANKING": return 55;
            case "CARD": case "CREDIT_CARD": case "DEBIT_CARD": return 56;
            default: return 55;
        }
    }
    
    private Payment createPaymentRecord(PaymentInitiateRequest request, InventoryReservation reservation, Order order) {
        // Create payment record
        Payment payment = new Payment();
        payment.setUserId(1); // Default user ID - would normally get from session
        payment.setMachineId(order.getMachineId()); // Get from order
        payment.setOrderId(order.getId());
        payment.setTotalAmount(cartService.getCartBySession(request.getSessionId()).getTotalAmount());
        payment.setStatus(50); // PENDING status from code_list
        payment.setPaymentMode(getPaymentModeCode(request.getPaymentMethod()));
        payment.setTransactionReference(null);
        payment.setRemarks("Payment initiated");
        payment.setIdempotencyKey(request.getIdempotencyKey());
        payment.setReservationId(reservation.getId()); // Use reservation.getId() instead of getReservationId()
        payment.setReservationStatus(60); // RESERVED status
        payment.setInitiatedAt(LocalDateTime.now());
        payment.setRetryCount(0);
        return paymentRepository.save(payment);
    }
    
    // Helper methods that need to be implemented based on your application's requirements
    private Long getCurrentUserId() {
        // Implement based on your authentication system
        // For example, if using Spring Security:
        // Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        // return ((UserDetails) auth.getPrincipal()).getId();
        return 1L; // Placeholder
    }
    
    private Long getMachineIdFromSession(String sessionId) {
        // Implement logic to get machine ID from session
        // This is just a placeholder
        return 1L;
    }
}
