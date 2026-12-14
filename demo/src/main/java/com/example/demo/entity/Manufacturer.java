package com.example.demo.entity;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "manufacturers")
public class Manufacturer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String country;

    @OneToMany(mappedBy = "manufacturer")
    private List<Product> products;
}
