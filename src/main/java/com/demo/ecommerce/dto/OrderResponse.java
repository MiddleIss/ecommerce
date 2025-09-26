package com.demo.ecommerce.dto;


import lombok.Data;

import java.math.*;
import java.time.LocalDateTime;

@Data
public class OrderResponse {
    private Long id;
    private String productName;
    private BigDecimal productPrice;
    private Integer quantity;
    private BigDecimal totalPrice;
    private String status;
    private LocalDateTime createdAt;
}
