package com.vending.admin.repository.productsrepo;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;

import com.vending.admin.dto.productsdto.ProductListDTO;
import com.vending.entity.Item;

public interface ProductListRepository extends JpaRepository<Item, Integer> {

    @Query("""
        SELECT new com.vending.admin.dto.productsdto.ProductListDTO(
            i.itemId,
            i.itemName,
            i.itemCategory,
            i.itemTaxRate,
            CASE 
                WHEN i.itemStatus = 1 THEN 'ACTIVE'
                ELSE 'INACTIVE'
            END
        )
        FROM Item i
    """)
    Page<ProductListDTO> getProducts(Pageable pageable);
}