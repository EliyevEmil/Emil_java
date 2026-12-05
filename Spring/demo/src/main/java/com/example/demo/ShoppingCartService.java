package com.example.shop;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("prototype")
public class ShoppingCartService {

    @PostConstruct
    public void init() {
        System.out.println("ShoppingCartService yaradildi! (Init)");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("ShoppingCartService mahv edildi! (Destroy)");
    }
}