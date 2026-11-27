package com.orchestrator_service.feign;


import com.orchestrator_service.dto.OrderRequest;
import com.orchestrator_service.dto.OrderResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ORDER-SERVICE")
public interface OrderFeignClient {

     @PutMapping("/orders")
     OrderResponse createOrder(@RequestBody OrderRequest orderRequest);

     @PutMapping("/orders/{id}/status")
     void updateOrderStatus(
             @PathVariable Long id,
             @RequestParam String status
     );


}
