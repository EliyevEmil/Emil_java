package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication10 {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication7.class, args);
    }

    @Bean
    public CommandLineRunner yoxla() {
        return args -> {
            User user = new User(1L, "Emil", 12);
            System.out.println(user);

            Student student = new Student();
            student.setId(10L);
            student.setAd("Seid");
            student.setSinif("7A");
            System.out.println(student);
        };
    }
}