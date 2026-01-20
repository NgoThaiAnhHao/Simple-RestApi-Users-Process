package com.springlove.chef_kitchen_app.service;

import com.springlove.chef_kitchen_app.dto.ProductCreateDTO;
import com.springlove.chef_kitchen_app.entity.ProductEntity;
import com.springlove.chef_kitchen_app.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // GET /api/v1/products
    @Override
    public List<ProductEntity> findAllProducts() {
        return productRepository.findAll();
    }

    // GET /api/v1/products/{id}
    @Override
    public ProductEntity findProductByProductId(Integer id) {
        return productRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));
    }

    // POST /api/v1/products
    @Override
    @Transactional
    public ProductEntity addNewProduct(ProductCreateDTO productCreateDTO) {
        ProductEntity product = new ProductEntity();

        product.setDish(productCreateDTO.getDish());
        product.setDescription(productCreateDTO.getDescription());
        product.setImageUrl(productCreateDTO.getImageUrl());
        product.setPrice(productCreateDTO.getPrice());

        return productRepository.save(product);
    }

    @Override
    public Page<ProductEntity> findAll(Pageable pageable) {
        return null;
    }

}
