package com.example.Springboot.Task7.List.Services;

import com.example.Springboot.Task7.List.Entities.Product;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service

public class ProductService {

        private HashMap<Integer, Product> productMap = new HashMap<>();

        public ProductService() {
            loadSampleProducts();
        }

        private void loadSampleProducts() {
            productMap.put(1, new Product(1, "Laptop", 500));
            productMap.put(2, new Product(2, "Phone", 300));
            productMap.put(3, new Product(3, "Tablet", 200));
        }

        public String deleteProductById(int productId) {

            if (!productMap.containsKey(productId)) {
                return "Product not found. No deletion performed.";
            }

            Product removedProduct = productMap.remove(productId);

            return "Product Deleted Successfully\n"
                    + "Product ID: " + removedProduct.getProudctId() + "..."
                    + "Product Name: " + removedProduct.getProudctName() + "..."
                    + "Status: Removed from inventory";
        }
    }
