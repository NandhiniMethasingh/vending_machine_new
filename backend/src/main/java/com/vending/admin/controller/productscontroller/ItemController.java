package com.vending.admin.controller.productscontroller;



import com.vending.admin.dto.productsdto.AssignItemDTO;
import com.vending.admin.dto.productsdto.ItemDTO;
import com.vending.admin.service.productsservice.ItemService;
import com.vending.admin.service.productsservice.MachineLayoutService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import com.vending.admin.dto.productsdto.ProductListDTO;
import com.vending.admin.service.productsservice.ProductListService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @Autowired
    private MachineLayoutService machineLayoutService;

    @PostMapping
    public ItemDTO createItem(@RequestBody ItemDTO dto) {
        return itemService.createItem(dto);
    }

    @GetMapping
    public List<ItemDTO> getAllItems() {
        return itemService.getAllItems();
    }

    @GetMapping("/{id}")
    public ItemDTO getItem(@PathVariable Integer id) {
        return itemService.getItemById(id);
    }

    @PutMapping("/{id}")
    public ItemDTO updateItem(@PathVariable Integer id,
                              @RequestBody ItemDTO dto) {
        return itemService.updateItem(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Integer id) {

        itemService.deleteItem(id);

        return "Item deleted successfully";
    }
    
    @PostMapping("/machines/{machineId}/rows/{rowId}/item")
public String assignItemToRow(@PathVariable Integer machineId,
                              @PathVariable Integer rowId,
                              @RequestBody AssignItemDTO dto) {

    machineLayoutService.assignItemToRow(machineId, rowId, dto);

    return "Item assigned successfully";
}
@Autowired
private ProductListService productListService;

@GetMapping("/list")
public Page<ProductListDTO> getProducts(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

    return productListService.getProducts(page, size);
}


}