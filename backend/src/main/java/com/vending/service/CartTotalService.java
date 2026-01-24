package com.vending.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.vending.dto.CartTotalsResponseDto;
import com.vending.dto.GstResultDto;
import com.vending.entity.CartItem;
import com.vending.repository.CartItemRepository;

@Service
public class CartTotalService {

	private final CartItemRepository cartItemRepository;
	private final GstCalculationService gstCalculationService;

	public CartTotalService(CartItemRepository cartItemRepository, GstCalculationService gstCalculationService) {
		this.cartItemRepository = cartItemRepository;
		this.gstCalculationService = gstCalculationService;
	}

	public CartTotalsResponseDto calculateCartTotals(Integer cartId) {

		List<CartItem> items = cartItemRepository.findByCartId(cartId);

		BigDecimal subTotal = BigDecimal.ZERO;
		BigDecimal gstTotal = BigDecimal.ZERO;
		BigDecimal finalTotal = BigDecimal.ZERO;

		BigDecimal gstRate = BigDecimal.ZERO;
		Integer gstType = null;

		for (CartItem item : items) {

			GstResultDto r = gstCalculationService.calculate(item.getItemId(), item.getUnitPrice(), item.getQuantity());

			subTotal = subTotal.add(r.getBaseAmount());
			gstTotal = gstTotal.add(r.getGstAmount());
			finalTotal = finalTotal.add(r.getTotalAmount());

			gstRate = r.getGstPercent();
			gstType = r.getGstType();
		}

		return new CartTotalsResponseDto(subTotal, gstTotal, finalTotal, gstRate, gstType);
	}
}
