package com.inventory_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InventoryRequest {
    private Long orderId;
    private String productCode;
    private Integer quantity;
}
