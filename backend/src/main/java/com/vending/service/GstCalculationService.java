package com.vending.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;


import com.vending.dto.GstResultDto;
import com.vending.repository.CodeListRepository;
import com.vending.repository.ItemRepository;
import com.vending.utils.Constants;

@Service
public class GstCalculationService {

    private final ItemRepository itemRepository;
    private final CodeListRepository codeListRepository;

    public GstCalculationService(
            ItemRepository itemRepository,
            CodeListRepository codeListRepository
    ) {
        this.itemRepository = itemRepository;
        this.codeListRepository = codeListRepository;
    }

    public GstResultDto calculate(Integer itemId,
                               BigDecimal unitPrice,
                               Integer quantity) {

        BigDecimal gstRate =
                itemRepository.findTaxRateByItemId(itemId);

        if (gstRate == null) {
            throw new IllegalStateException(
                "GST tax rate not defined for item " + itemId
            );
        }

        Integer gstType =
                codeListRepository.findGstCalculationTypes()
                                  .stream()
                                  .findFirst()
                                  .orElseThrow(() ->
                                      new IllegalStateException(
                                          "GST calculation type not configured"
                                      )
                                  );

        BigDecimal qty = BigDecimal.valueOf(quantity);
        BigDecimal baseAmount;
        BigDecimal gstAmount;
        BigDecimal totalAmount;

        if (gstType == Constants.GST_INCLUSIVE) {

            totalAmount = unitPrice.multiply(qty);

            gstAmount = totalAmount
                .multiply(gstRate)
                .divide(
                    gstRate.add(BigDecimal.valueOf(100)),
                    2,
                    RoundingMode.HALF_UP
                );

            baseAmount = totalAmount.subtract(gstAmount);

        } else {

            baseAmount = unitPrice.multiply(qty);

            gstAmount = baseAmount
                .multiply(gstRate)
                .divide(BigDecimal.valueOf(100),
                        2,
                        RoundingMode.HALF_UP);

            totalAmount = baseAmount.add(gstAmount);
        }

        return new GstResultDto(
            baseAmount,
            gstAmount,
            totalAmount,
            gstRate,
            gstType
        );
    }
}



