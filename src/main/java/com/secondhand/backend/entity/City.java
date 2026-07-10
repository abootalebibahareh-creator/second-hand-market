package com.secondhand.backend.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class City {

    @OneToMany(mappedBy = "city")
    private List<Product> products;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

}