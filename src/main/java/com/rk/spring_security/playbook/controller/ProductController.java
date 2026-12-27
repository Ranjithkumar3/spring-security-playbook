package com.rk.spring_security.playbook.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController()
@RequestMapping("/products")
public class ProductController {
    private record Product(
            int id,
            String name,
            Double price
    ) {}

    List<Product> products = new ArrayList<>(List.of(
            new Product(1, "iPhone", 399.0),
            new Product(2, "Macbook Pro", 599.0)
    ));

    @GetMapping()
    public List<Product> getProducts() {
        return products;
    }

    @PostMapping()
    public List<Product> saveProduct(@RequestBody Product product) {
        products.add(product);
        return products;
    }
}
