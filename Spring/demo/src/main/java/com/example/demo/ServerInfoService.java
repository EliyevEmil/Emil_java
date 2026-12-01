package com.example.demo;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ServerInfoService {

    @Value("${server.port:8080}")
    private int port;

    @PostConstruct
    public void portuGoster() {
        System.out.println("Istifade olunan port: " + port);
    }
}