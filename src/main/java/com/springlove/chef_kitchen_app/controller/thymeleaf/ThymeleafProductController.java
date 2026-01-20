package com.springlove.chef_kitchen_app.controller.thymeleaf;


import com.springlove.chef_kitchen_app.entity.ProductEntity;
import com.springlove.chef_kitchen_app.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ThymeleafProductController {
    private final ProductService productService;

    public ThymeleafProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("products", productService.findAllProducts());
        return "dashboard";
    }

    // GET /api/v1/products/{id}
//    @GetMapping("/products/{id}")
//    public ProductEntity findProductByProductId(@PathVariable Integer id) {
//        return productService.findProductByProductId(id);
//    }

    // POST /api/v1/products
//    @PostMapping("/products")
//    public ProductEntity addNewProduct(@Valid @RequestBody ProductCreateDTO productCreateDTO) {
//        return productService.addNewProduct(productCreateDTO);
//    }


}
