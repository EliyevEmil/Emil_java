package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ShopProperties shopProperties;

    public double calculateDeliveryPrice(double productPrice) {
        if (productPrice >= shopProperties.getFreeDeliveryLimit()) {
            return 0.0;
        } else {
            return shopProperties.getDeliveryPrice();
        }
    }
}