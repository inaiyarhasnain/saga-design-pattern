package com.orchestrator_service.dto;

import lombok.Data;

@Data
public class OrderRequest {
    private String productCode;
    private Integer quantity;
    private Double amount;


}
