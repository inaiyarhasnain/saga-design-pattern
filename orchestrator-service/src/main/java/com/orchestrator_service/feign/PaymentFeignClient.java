package com.orchestrator_service.feign;

import com.orchestrator_service.dto.OrderResponse;
import com.orchestrator_service.dto.PaymentResponse;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "PAYMENT-SERVICE")
public interface PaymentFeignClient {

    @PostMapping("/payments")
    PaymentResponse makePayment(@RequestBody OrderResponse order);

}