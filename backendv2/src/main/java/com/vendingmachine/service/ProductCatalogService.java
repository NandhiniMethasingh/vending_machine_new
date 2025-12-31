package com.vendingmachine.service;

import com.vendingmachine.dto.ProductCatalogResponse;
import com.vendingmachine.entity.*;
import com.vendingmachine.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductCatalogService {

    @Autowired
    private MachineSlotRepository machineSlotRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private RateCardMasterRepository rateCardMasterRepository;

    @Autowired
    private VMInventoryMasterRepository vmInventoryMasterRepository;

    public ProductCatalogResponse getMachineProducts(Integer machineId) {
        // Get all active slots for the machine
        List<MachineSlot> slots = machineSlotRepository.findActiveSlotsByMachineId(machineId);
        
        if (slots.isEmpty()) {
            return new ProductCatalogResponse(new ArrayList<>());
        }

        // Extract slot IDs and item IDs
        List<Integer> slotIds = slots.stream().map(MachineSlot::getSltId).collect(Collectors.toList());
        List<Integer> itemIds = slots.stream().map(MachineSlot::getSltItemId).collect(Collectors.toList());

        // Get items
        List<Item> items = itemRepository.findAllById(itemIds);
        Map<Integer, Item> itemMap = items.stream().collect(Collectors.toMap(Item::getItemId, item -> item));

        // Get inventory for slots
        List<VMInventoryMaster> inventories = vmInventoryMasterRepository.findBySlotIds(slotIds);
        Map<Integer, VMInventoryMaster> inventoryMap = inventories.stream()
                .collect(Collectors.toMap(VMInventoryMaster::getVmiSltId, inventory -> inventory));

        // Get current rates for all items
        LocalDate currentDate = LocalDate.now();
        List<RateCardMaster> rates = new ArrayList<>();
        for (Integer itemId : itemIds) {
            RateCardMaster rate = rateCardMasterRepository.findCurrentRate(machineId, itemId, currentDate);
            if (rate != null) {
                rates.add(rate);
            }
        }
        Map<Integer, RateCardMaster> rateMap = rates.stream()
                .collect(Collectors.toMap(RateCardMaster::getRcmItemId, rate -> rate));

        // Build product list
        List<ProductCatalogResponse.ProductItem> products = new ArrayList<>();
        for (MachineSlot slot : slots) {
            Item item = itemMap.get(slot.getSltItemId());
            if (item != null) {
                VMInventoryMaster inventory = inventoryMap.get(slot.getSltId());
                RateCardMaster rate = rateMap.get(slot.getSltItemId());
                
                Integer availableQty = (inventory != null) ? inventory.getVmiSltQuantity() : 0;
                BigDecimal price = (rate != null) ? rate.getRcmItemPrice() : BigDecimal.ZERO;
                
                ProductCatalogResponse.ProductItem productItem = new ProductCatalogResponse.ProductItem(
                        slot.getSltId(),
                        item.getItemId(),
                        item.getItemName(),
                        item.getItemDescription(),
                        item.getItemImageUrl(),
                        price,
                        availableQty
                );
                
                // Only include products that have price and quantity
                if (price.compareTo(BigDecimal.ZERO) > 0 && availableQty > 0) {
                    products.add(productItem);
                }
            }
        }

        return new ProductCatalogResponse(products);
    }
}
