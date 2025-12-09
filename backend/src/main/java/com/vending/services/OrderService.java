package com.vending.services;

import com.vending.dto.CheckoutRequestDTO;
import com.vending.models.*;
import com.vending.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentDetailRepository paymentDetailRepository;
    private final TransactionHistoryRepository transactionHistoryRepository;
    private final DispenseLogRepository dispenseLogRepository;
    private final MachineSlotRepository machineSlotRepository;
    private final VendingMachineService vendingMachineService;

    public OrderService(OrderRepository orderRepository,
                       OrderItemRepository orderItemRepository,
                       CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       PaymentRepository paymentRepository,
                       PaymentDetailRepository paymentDetailRepository,
                       TransactionHistoryRepository transactionHistoryRepository,
                       DispenseLogRepository dispenseLogRepository,
                       MachineSlotRepository machineSlotRepository,
                       VendingMachineService vendingMachineService) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.paymentRepository = paymentRepository;
        this.paymentDetailRepository = paymentDetailRepository;
        this.transactionHistoryRepository = transactionHistoryRepository;
        this.dispenseLogRepository = dispenseLogRepository;
        this.machineSlotRepository = machineSlotRepository;
        this.vendingMachineService = vendingMachineService;
    }

    @Transactional
    public Order processCheckout(UUID userId, CheckoutRequestDTO request) {
        logger.info("Processing checkout for user {} and machine {}", userId, request.getMachineId());

        VendingMachine machine = vendingMachineService.getMachineById(request.getMachineId());
        
        Cart cart = cartRepository.findByUserIdAndMachineId(userId, request.getMachineId())
                .orElseThrow(() -> new RuntimeException("No active cart found for this machine"));

        List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getId());
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        BigDecimal totalAmount = cartItems.stream()
                .map(CartItem::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = createOrder(userId, request.getMachineId(), totalAmount);
        
        createOrderItems(order, cartItems);
        
        Payment payment = createPayment(userId, request.getMachineId(), totalAmount);
        
        createPaymentDetails(payment, cartItems);
        
        createTransactionHistory(payment, order, userId);
        
        createDispenseLogs(order, cartItems, request.getMachineId());
        
        updateMachineStock(cartItems);
        
        cartItemRepository.deleteByCartId(cart.getId());
        cartRepository.delete(cart);

        logger.info("Checkout completed successfully for order {}", order.getId());
        return order;
    }

    private Order createOrder(UUID userId, UUID machineId, BigDecimal totalAmount) {
        Order order = new Order();
        order.setUserId(userId);
        order.setMachineId(machineId);
        order.setTotalAmount(totalAmount);
        order.setStatus(1); // PENDING
        return orderRepository.save(order);
    }

    private void createOrderItems(Order order, List<CartItem> cartItems) {
        for (CartItem cartItem : cartItems) {
            MachineSlot slot = machineSlotRepository.findByMachineIdAndProductId(order.getMachineId(), cartItem.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product slot not found"));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(order.getId());
            orderItem.setSlotId(slot.getId());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(cartItem.getProduct().getPrice());
            orderItemRepository.save(orderItem);
        }
    }

    private Payment createPayment(UUID userId, UUID machineId, BigDecimal totalAmount) {
        Payment payment = new Payment();
        payment.setUserId(userId);
        payment.setMachineId(machineId);
        payment.setTotalAmount(totalAmount);
        payment.setStatus(1); // PENDING
        payment.setTransactionReference("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        return paymentRepository.save(payment);
    }

    private void createPaymentDetails(Payment payment, List<CartItem> cartItems) {
        for (CartItem cartItem : cartItems) {
            PaymentDetail detail = new PaymentDetail();
            detail.setPaymentId(payment.getId());
            detail.setProductId(cartItem.getProductId());
            detail.setQuantity(cartItem.getQuantity());
            detail.setUnitPrice(cartItem.getProduct().getPrice());
            detail.setSubtotal(cartItem.getTotalAmount());
            detail.setDispenseStatus(1); // PENDING
            paymentDetailRepository.save(detail);
        }
    }

    private void createTransactionHistory(Payment payment, Order order, UUID userId) {
        TransactionHistory history = new TransactionHistory();
        history.setPaymentId(payment.getId());
        history.setOrderId(order.getId());
        history.setUserId(userId);
        history.setAmount(payment.getTotalAmount());
        history.setStatus(1); // SUCCESS
        transactionHistoryRepository.save(history);
    }

    private void createDispenseLogs(Order order, List<CartItem> cartItems, UUID machineId) {
        for (CartItem cartItem : cartItems) {
            MachineSlot slot = machineSlotRepository.findByMachineIdAndProductId(machineId, cartItem.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product slot not found"));

            DispenseLog dispenseLog = new DispenseLog();
            dispenseLog.setOrderId(order.getId());
            dispenseLog.setSlotId(slot.getId());
            dispenseLog.setMachineId(machineId);
            dispenseLog.setQuantity(cartItem.getQuantity());
            dispenseLog.setStatus(1); // PENDING
            dispenseLogRepository.save(dispenseLog);
        }
    }

    private void updateMachineStock(List<CartItem> cartItems) {
        for (CartItem cartItem : cartItems) {
            MachineSlot slot = machineSlotRepository.findByMachineIdAndProductId(
                    cartItem.getCart().getMachineId(), cartItem.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product slot not found"));

            int newQuantity = slot.getQuantity() - cartItem.getQuantity();
            if (newQuantity < 0) {
                throw new RuntimeException("Insufficient stock for product: " + cartItem.getProduct().getName());
            }
            slot.setQuantity(newQuantity);
            machineSlotRepository.save(slot);
        }
    }

    public Order getOrder(UUID orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public List<Order> getUserOrders(UUID userId) {
        return orderRepository.findByUserId(userId);
    }
}
