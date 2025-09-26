package com.demo.ecommerce.model;

import com.demo.ecommerce.model.*;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Product product;

    private Integer quantity;
    private String status;

    private LocalDateTime createdAt = LocalDateTime.now();
}