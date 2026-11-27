package com.orchestrator_service.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderResponse {
    private Long id;
    private String productCode;
    private Integer quantity;
    private Double amount;
    private String status;
}
