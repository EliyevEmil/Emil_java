package com.example.shop;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MainApplication implements CommandLineRunner {

    private final ProductService productService;
    private final ApplicationContext context;

    public MainApplication(ProductService productService, ApplicationContext context) {
        this.productService = productService;
        this.context = context;
    }

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- Test 1: Catdirilma Hesablanmasi ---");
        System.out.println("50 AZN ucun catdirilma: " + productService.calculateDeliveryPrice(50));
        System.out.println("120 AZN ucun catdirilma: " + productService.calculateDeliveryPrice(120));

        System.out.println("\n--- Test 2: ShoppingCartService (Prototype) ---");
        ShoppingCartService cart1 = context.getBean(ShoppingCartService.class);
        ShoppingCartService cart2 = context.getBean(ShoppingCartService.class);
    }
}