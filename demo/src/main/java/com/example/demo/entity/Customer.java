package com.example.demo.entity;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullname;
    private String email;
    private String address;

    @OneToMany(mappedBy = "customer")
    private List<Order> orders;
}
