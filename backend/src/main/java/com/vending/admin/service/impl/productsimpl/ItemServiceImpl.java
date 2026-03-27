package com.vending.admin.service.impl.productsimpl;



import com.vending.admin.dto.productsdto.ItemDTO;
import com.vending.entity.Item;
import com.vending.repository.ItemRepository;
import com.vending.admin.service.productsservice.ItemService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public ItemDTO createItem(ItemDTO dto) {

        Item item = new Item();

        item.setItemName(dto.getItemName());
        item.setItemDescription(dto.getItemDescription());
        item.setItemImageUrl(dto.getItemImageUrl());
        item.setItemCategory(dto.getItemCategory());
        item.setItemGstPercentage(dto.getItemGstPercentage());
        item.setItemHsnCode(dto.getItemHsnCode());
        item.setItemTaxRate(dto.getItemTaxRate());
        item.setItemStatus(dto.getItemStatus());

        Item savedItem = itemRepository.save(item);

        dto.setItemId(savedItem.getItemId());

        return dto;
    }

    @Override
    public List<ItemDTO> getAllItems() {

        return itemRepository.findAll()
                .stream()
                .map(item -> {

                    ItemDTO dto = new ItemDTO();

                    dto.setItemId(item.getItemId());
                    dto.setItemName(item.getItemName());
                    dto.setItemDescription(item.getItemDescription());
                    dto.setItemImageUrl(item.getItemImageUrl());
                    dto.setItemCategory(item.getItemCategory());
                    dto.setItemGstPercentage(item.getItemGstPercentage());
                    dto.setItemHsnCode(item.getItemHsnCode());
                    dto.setItemTaxRate(item.getItemTaxRate());
                    dto.setItemStatus(item.getItemStatus());

                    return dto;

                }).collect(Collectors.toList());
    }

    @Override
    public ItemDTO getItemById(Integer id) {

        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        ItemDTO dto = new ItemDTO();

        dto.setItemId(item.getItemId());
        dto.setItemName(item.getItemName());
        dto.setItemDescription(item.getItemDescription());
        dto.setItemImageUrl(item.getItemImageUrl());
        dto.setItemCategory(item.getItemCategory());
        dto.setItemGstPercentage(item.getItemGstPercentage());
        dto.setItemHsnCode(item.getItemHsnCode());
        dto.setItemTaxRate(item.getItemTaxRate());
        dto.setItemStatus(item.getItemStatus());

        return dto;
    }

    @Override
    public ItemDTO updateItem(Integer id, ItemDTO dto) {

        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setItemName(dto.getItemName());
        item.setItemDescription(dto.getItemDescription());
        item.setItemImageUrl(dto.getItemImageUrl());
        item.setItemCategory(dto.getItemCategory());
        item.setItemGstPercentage(dto.getItemGstPercentage());
        item.setItemHsnCode(dto.getItemHsnCode());
        item.setItemTaxRate(dto.getItemTaxRate());
        item.setItemStatus(dto.getItemStatus());

        itemRepository.save(item);

        dto.setItemId(id);

        return dto;
    }

    @Override
    public void deleteItem(Integer id) {

        itemRepository.deleteById(id);
    }
}