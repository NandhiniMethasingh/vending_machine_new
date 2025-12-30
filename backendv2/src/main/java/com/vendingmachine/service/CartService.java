package com.vendingmachine.service;

import com.vendingmachine.dto.*;
import com.vendingmachine.entity.*;
import com.vendingmachine.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private RateCardMasterRepository rateCardMasterRepository;

    @Autowired
    private TempUserRepository tempUserRepository;

    @Transactional
    public CartInitResponse initCart(CartInitRequest request) {
        // Validate session exists
        if (!tempUserRepository.existsByTempSessionId(request.getSessionId())) {
            throw new RuntimeException("Invalid session ID");
        }

        // Check if cart already exists for this session and machine
        Optional<Cart> existingCart = cartRepository.findActiveCartBySessionAndMachine(
                request.getSessionId(), request.getMachineId());

        if (existingCart.isPresent()) {
            Cart cart = existingCart.get();
            return new CartInitResponse(cart.getCrtId(), cart.getCrtSessionId(), 
                    cart.getCrtMachineId(), "EXISTING");
        }

        // Create new cart
        Cart cart = new Cart(request.getSessionId(), request.getMachineId());
        cart.setCrtStatus(23); // EMPTY status from tb_code_list
        cart.setCrtUserId(1); // Use existing user_id = 1 for now
        cart = cartRepository.save(cart);

        return new CartInitResponse(cart.getCrtId(), cart.getCrtSessionId(), 
                cart.getCrtMachineId(), "CREATED");
    }

    @Transactional
    public CartResponse addToCart(AddToCartRequest request) {
        // Validate cart exists
        Optional<Cart> cartOpt = cartRepository.findById(request.getCartId());
        if (cartOpt.isEmpty()) {
            throw new RuntimeException("Cart not found");
        }

        Cart cart = cartOpt.get();

        // Get item and validate
        Optional<Item> itemOpt = itemRepository.findById(request.getItemId());
        if (itemOpt.isEmpty()) {
            throw new RuntimeException("Item not found");
        }

        Item item = itemOpt.get();

        // Get current price for the item
        RateCardMaster rate = rateCardMasterRepository.findCurrentRate(
                cart.getCrtMachineId(), request.getItemId(), LocalDate.now());
        if (rate == null) {
            throw new RuntimeException("Price not available for this item");
        }

        BigDecimal unitPrice = rate.getRcmItemPrice();

        // Check if item already exists in cart
        Optional<CartItem> existingItemOpt = cartItemRepository.findByCitCartIdAndCitItemId(
                request.getCartId(), request.getItemId());

        CartItem cartItem;
        if (existingItemOpt.isPresent()) {
            // Update existing item quantity
            cartItem = existingItemOpt.get();
            cartItem.setCitQuantity(cartItem.getCitQuantity() + request.getQuantity());
            cartItem.setCitTotalAmount(unitPrice.multiply(BigDecimal.valueOf(cartItem.getCitQuantity())));
        } else {
            // Add new item to cart
            cartItem = new CartItem(request.getCartId(), request.getItemId(), 
                    request.getQuantity(), unitPrice);
        }

        cartItem = cartItemRepository.save(cartItem);

        // Update cart totals
        updateCartTotals(cart);

        return getCartDetails(cart.getCrtId());
    }

    public CartResponse viewCart(Integer cartId) {
        return getCartDetails(cartId);
    }

    private void updateCartTotals(Cart cart) {
        List<CartItem> items = cartItemRepository.findByCitCartId(cart.getCrtId());
        
        int totalPieces = items.stream().mapToInt(CartItem::getCitQuantity).sum();
        BigDecimal totalAmount = items.stream()
                .map(CartItem::getCitTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        cart.setCrtTotalPieces(totalPieces);
        cart.setCrtTotalAmount(totalAmount);
        
        if (totalPieces > 0) {
            cart.setCrtStatus(24); // FILLED status
        } else {
            cart.setCrtStatus(23); // EMPTY status
        }

        cartRepository.save(cart);
    }

    private CartResponse getCartDetails(Integer cartId) {
        Optional<Cart> cartOpt = cartRepository.findById(cartId);
        if (cartOpt.isEmpty()) {
            throw new RuntimeException("Cart not found");
        }

        Cart cart = cartOpt.get();
        List<CartItem> items = cartItemRepository.findByCitCartId(cartId);

        // Get item details
        List<Integer> itemIds = items.stream().map(CartItem::getCitItemId).collect(Collectors.toList());
        List<Item> itemDetails = itemRepository.findAllById(itemIds);
        Map<Integer, Item> itemMap = itemDetails.stream()
                .collect(Collectors.toMap(Item::getItemId, item -> item));

        // Build cart items response
        List<CartResponse.CartItemResponse> itemResponses = new ArrayList<>();
        for (CartItem item : items) {
            Item itemDetail = itemMap.get(item.getCitItemId());
            if (itemDetail != null) {
                CartResponse.CartItemResponse itemResponse = new CartResponse.CartItemResponse(
                        item.getCitItemId(),
                        itemDetail.getItemName(),
                        item.getCitQuantity(),
                        item.getCitUnitPrice(),
                        item.getCitTotalAmount()
                );
                itemResponses.add(itemResponse);
            }
        }

        String statusText = getStatusText(cart.getCrtStatus());

        return new CartResponse(
                cart.getCrtId(),
                cart.getCrtSessionId(),
                cart.getCrtMachineId(),
                cart.getCrtTotalPieces(),
                cart.getCrtTotalAmount(),
                statusText,
                itemResponses
        );
    }

    private String getStatusText(Integer statusCode) {
        switch (statusCode) {
            case 23: return "EMPTY";
            case 24: return "FILLED";
            case 25: return "CHECKOUT";
            default: return "UNKNOWN";
        }
    }
}
