
package com.example.webdev2;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {

    private final List<Product> products = Arrays.asList(
        new Product("Laptop", 45000),
        new Product("Mouse", 800),
        new Product("Keyboard", 1500),
        new Product("Monitor", 12000),
        new Product("Headset", 2500),
        new Product("Printer", 8500)
    );

    public List<Product> getProducts() {
        return products;
    }
}
