package com.springlove.chef_kitchen_app.controller.restapi;

import com.springlove.chef_kitchen_app.dto.ProductCreateDTO;
import com.springlove.chef_kitchen_app.entity.ProductEntity;
import com.springlove.chef_kitchen_app.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET /api/v1/products
    @GetMapping("/products")
    public List<ProductEntity> findAllProducts() {
        return productService.findAllProducts();
    }

    // GET /api/v1/products/{id}
    @GetMapping("/products/{id}")
    public ProductEntity findProductByProductId(@PathVariable Integer id) {
        return productService.findProductByProductId(id);
    }

    // POST /api/v1/products
    @PostMapping("/products")
    public ProductEntity addNewProduct(@Valid @RequestBody ProductCreateDTO productCreateDTO) {
        return productService.addNewProduct(productCreateDTO);
    }
    
    
}
