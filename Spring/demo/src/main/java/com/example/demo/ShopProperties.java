package com.example.shop;

import lombok.;
import lombok.;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "shop")
public class ShopProperties {

    private String name;
    private String currency;
    private double deliveryPrice;
    private double freeDeliveryLimit;
    private Support support = new Support();

    public static class Support {
        private String email;
        private String phone;
    }
}