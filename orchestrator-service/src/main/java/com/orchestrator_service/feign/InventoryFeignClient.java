package com.orchestrator_service.feign;

import com.orchestrator_service.dto.OrderRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "INVENTORY-SERVICE")
public interface InventoryFeignClient {

    @PostMapping("/inventory/reserve")
    String reserveInventory(@RequestBody OrderRequest orderRequest);

    @PostMapping("/inventory/release")
    String releaseInventory(@RequestBody OrderRequest orderRequest);
}
