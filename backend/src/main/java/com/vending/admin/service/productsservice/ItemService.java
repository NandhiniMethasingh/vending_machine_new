package com.vending.admin.service.productsservice;



import com.vending.admin.dto.productsdto.ItemDTO;
import java.util.List;

public interface ItemService {

    ItemDTO createItem(ItemDTO itemDTO);

    List<ItemDTO> getAllItems();

    ItemDTO getItemById(Integer id);

    ItemDTO updateItem(Integer id, ItemDTO itemDTO);

    void deleteItem(Integer id);
}
