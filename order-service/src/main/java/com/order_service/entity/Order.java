package com.order_service.entity;

import com.order_service.constant.OrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String productCode;
    private Integer quantity;
    private Double amount;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;
}
