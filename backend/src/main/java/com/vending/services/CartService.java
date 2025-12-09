package com.vending.services;

import com.vending.dto.*;
import com.vending.models.*;
import com.vending.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CartService {

    private static final Logger logger = LoggerFactory.getLogger(CartService.class);

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final VendingMachineService vendingMachineService;
    private final MachineSlotRepository machineSlotRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository,
                      CartItemRepository cartItemRepository,
                      VendingMachineService vendingMachineService,
                      MachineSlotRepository machineSlotRepository,
                      ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.vendingMachineService = vendingMachineService;
        this.machineSlotRepository = machineSlotRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public CartDTO addToCart(UUID userId, String machineSecret, AddToCartRequestDTO request) {
        logger.info("Adding product {} to cart for user {}", request.getProductId(), userId);

        VendingMachine machine = vendingMachineService.getMachineBySecret(machineSecret);
        
        Cart cart = getOrCreateCart(userId, machine.getId());
        
        MachineSlot slot = machineSlotRepository.findByMachineIdAndProductId(machine.getId(), request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not available in this machine"));

        if (slot.getQuantity() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock. Available: " + slot.getQuantity());
        }

        Product product = slot.getProduct();
        if (product == null) {
            throw new RuntimeException("Product not found");
        }

        CartItem existingItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), request.getProductId()).orElse(null);
        
        if (existingItem != null) {
            int newQuantity = existingItem.getQuantity() + request.getQuantity();
            if (slot.getQuantity() < newQuantity) {
                throw new RuntimeException("Insufficient stock for requested quantity");
            }
            existingItem.setQuantity(newQuantity);
            existingItem.setTotalAmount(product.getPrice().multiply(BigDecimal.valueOf(newQuantity)));
            cartItemRepository.save(existingItem);
            logger.info("Updated existing cart item quantity to {}", newQuantity);
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setCartId(cart.getId());
            cartItem.setProductId(request.getProductId());
            cartItem.setQuantity(request.getQuantity());
            cartItem.setTotalAmount(product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
            cartItemRepository.save(cartItem);
            logger.info("Added new cart item");
        }

        return getCartDetails(cart.getId());
    }

    @Transactional
    public CartDTO removeFromCart(UUID userId, UUID cartId, UUID productId) {
        logger.info("Removing product {} from cart {}", productId, cartId);

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        if (!cart.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized access to cart");
        }

        CartItem item = cartItemRepository.findByCartIdAndProductId(cartId, productId)
                .orElseThrow(() -> new RuntimeException("Item not found in cart"));

        cartItemRepository.delete(item);
        logger.info("Removed item from cart");

        return getCartDetails(cartId);
    }

    @Transactional
    public void clearCart(UUID cartId) {
        logger.info("Clearing cart {}", cartId);
        cartItemRepository.deleteByCartId(cartId);
    }

    public CartDTO getCart(UUID userId, String machineSecret) {
        VendingMachine machine = vendingMachineService.getMachineBySecret(machineSecret);
        
        Cart cart = cartRepository.findByUserIdAndMachineId(userId, machine.getId())
                .orElse(null);

        if (cart == null) {
            return createEmptyCartResponse(userId, machine.getId());
        }

        return getCartDetails(cart.getId());
    }

    private Cart getOrCreateCart(UUID userId, UUID machineId) {
        return cartRepository.findByUserIdAndMachineId(userId, machineId)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUserId(userId);
                    newCart.setMachineId(machineId);
                    return cartRepository.save(newCart);
                });
    }

    private CartDTO getCartDetails(UUID cartId) {
        List<CartItem> items = cartItemRepository.findByCartIdWithProduct(cartId);
        Cart cart = cartRepository.findById(cartId).orElse(null);
        
        if (cart == null) {
            throw new RuntimeException("Cart not found");
        }

        VendingMachine machine = vendingMachineService.getMachineById(cart.getMachineId());

        List<CartItemDTO> itemDTOs = items.stream()
                .map(this::convertToCartItemDTO)
                .collect(Collectors.toList());

        BigDecimal totalAmount = itemDTOs.stream()
                .map(CartItemDTO::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Integer totalItems = itemDTOs.stream()
                .mapToInt(CartItemDTO::getQuantity)
                .sum();

        CartDTO cartDTO = new CartDTO();
        cartDTO.setCartId(cartId);
        cartDTO.setUserId(cart.getUserId());
        cartDTO.setMachineId(cart.getMachineId());
        cartDTO.setMachineLocation(machine.getLocation());
        cartDTO.setItems(itemDTOs);
        cartDTO.setTotalAmount(totalAmount);
        cartDTO.setTotalItems(totalItems);

        return cartDTO;
    }

    private CartDTO createEmptyCartResponse(UUID userId, UUID machineId) {
        CartDTO cartDTO = new CartDTO();
        cartDTO.setUserId(userId);
        cartDTO.setMachineId(machineId);
        cartDTO.setItems(List.of());
        cartDTO.setTotalAmount(BigDecimal.ZERO);
        cartDTO.setTotalItems(0);
        return cartDTO;
    }

    private CartItemDTO convertToCartItemDTO(CartItem item) {
        CartItemDTO dto = new CartItemDTO();
        dto.setItemId(item.getId());
        dto.setProductId(item.getProductId());
        dto.setQuantity(item.getQuantity());
        dto.setTotalAmount(item.getTotalAmount());

        if (item.getProduct() != null) {
            dto.setProductName(item.getProduct().getName());
            dto.setProductDescription(item.getProduct().getDescription());
            dto.setProductImageUrl(item.getProduct().getImageUrl());
            dto.setUnitPrice(item.getProduct().getPrice());
        }

        return dto;
    }
}
