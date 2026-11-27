package com.orchestrator_service.controller;

import com.orchestrator_service.dto.OrderRequest;
import com.orchestrator_service.service.SagaService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/saga")
public class SagaController {

    private static final Logger log =
            LoggerFactory.getLogger(SagaController.class);

    private final SagaService sagaService;

    public SagaController(SagaService sagaService) {
        this.sagaService = sagaService;
    }

    // Place Order
    @PostMapping("/place-order")
    public ResponseEntity<String> placeOrder(
            @RequestBody OrderRequest request) {

        log.info("Received request to place order for product: {}",
                request.getProductCode());

        String response = sagaService.placeOrder(request);

        log.info("Saga execution completed: {}", response);

        return ResponseEntity.ok(response);
    }
}
