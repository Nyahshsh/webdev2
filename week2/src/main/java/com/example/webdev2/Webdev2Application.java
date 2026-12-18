
package com.example.webdev2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class Webdev2Application {

    public static void main(String[] args) {
        SpringApplication.run(Webdev2Application.class, args);
    }

    @Bean
    public CommandLineRunner run(ProductService productService) {

        return args -> {

            System.out.println();
            System.out.println("================================");
            System.out.println("         PRODUCT REPORT");
            System.out.println("================================");

            System.out.println("Shop: " + productService.getShopName());
            System.out.println("Currency: " + productService.getShopCurrency());

            System.out.println();
            System.out.println("Products above PHP 5000:");
            System.out.println();

            List<Product> products =
                    productService.getProductsAbovePrice(5000);

            for (Product product : products) {
                System.out.println(
                    product.getName() + " - "
                    + productService.getShopCurrency() + " "
                    + product.getPrice()
                );
            }

            System.out.println("================================");
        };
    }
}
