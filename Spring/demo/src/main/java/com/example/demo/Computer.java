package com.example.demo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Computers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Computer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String model;

    private Integer ramGb;
    private Double price;
}