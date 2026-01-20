package com.springlove.chef_kitchen_app.service;

import com.springlove.chef_kitchen_app.dto.ProductCreateDTO;
import com.springlove.chef_kitchen_app.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    List<ProductEntity> findAllProducts();

    ProductEntity findProductByProductId(Integer id);

    ProductEntity addNewProduct(ProductCreateDTO productCreateDTO);

    Page<ProductEntity> findAll(Pageable pageable);
}
