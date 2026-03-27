package com.vending.admin.service.impl.productsimpl;



import com.vending.admin.dto.productsdto.ProductListDTO;
import com.vending.admin.repository.productsrepo.ProductListRepository;
import com.vending.admin.service.productsservice.ProductListService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class ProductListServiceImpl implements ProductListService {

    @Autowired
    private ProductListRepository repository;

    @Override
    public Page<ProductListDTO> getProducts(int page, int size) {
        return repository.getProducts(PageRequest.of(page, size));
    }
}
