package com.vending.admin.service.productsservice;



import com.vending.admin.dto.productsdto.ProductListDTO;
import org.springframework.data.domain.Page;

public interface ProductListService {

    Page<ProductListDTO> getProducts(int page, int size);
}