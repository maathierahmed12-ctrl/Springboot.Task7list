package com.example.Springboot.Task7.List.Controllers;

import com.example.Springboot.Task7.List.Services.ProductService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/products")

public class ProductController {
        private final ProductService productService;

        public ProductController(ProductService productService) {
            this.productService = productService;
        }

        @DeleteMapping("/{id}")
        public String deleteProduct(@PathVariable int id) {
            return productService.deleteProductById(id);
        }
    }

