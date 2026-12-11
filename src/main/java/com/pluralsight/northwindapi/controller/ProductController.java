package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product(1, "Chai", 18.00, 39));
        products.add(new Product(2, "Chang", 19.00, 17));
        products.add(new Product(3, "Aniseed Syrup", 10.00, 13));
        products.add(new Product(4, "Chef Anton's Cajun Seasoning", 22.00, 53));
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Integer id) {

        for (Product product : products) {
            if (product.getProductId().equals(id)) {
                return product;
            }
        }

        return null;
    }
}
