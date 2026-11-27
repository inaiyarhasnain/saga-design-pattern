
package com.orchestrator_service.service;

import com.orchestrator_service.dto.OrderRequest;
import com.orchestrator_service.dto.OrderResponse;
import com.orchestrator_service.dto.PaymentResponse;

import com.orchestrator_service.feign.InventoryFeignClient;
import com.orchestrator_service.feign.OrderFeignClient;
import com.orchestrator_service.feign.PaymentFeignClient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SagaService {

    private static final Logger log =
            LoggerFactory.getLogger(SagaService.class);

    private final OrderFeignClient orderClient;
    private final InventoryFeignClient inventoryClient;
    private final PaymentFeignClient paymentClient;

    public SagaService(
            OrderFeignClient orderClient,
            InventoryFeignClient inventoryClient,
            PaymentFeignClient paymentClient) {

        this.orderClient = orderClient;
        this.inventoryClient = inventoryClient;
        this.paymentClient = paymentClient;
    }

    public String placeOrder(OrderRequest request) {

        log.info("Saga Started for product: {}", request.getProductCode());

        // STEP 1: Create Order
        OrderResponse orderResponse = orderClient.createOrder(request);

        Long orderId = orderResponse.getId();

        log.info("Order Created. Order ID: {}", orderId);

        // STEP 2: Reserve Inventory
        try {

            log.info("Reserving Inventory");

            inventoryClient.reserveInventory(request);

            orderClient.updateOrderStatus(orderId, "INVENTORY_RESERVED");

            log.info("Inventory Reserved Successfully");

        } catch (RuntimeException ex) {

            log.error("Inventory Reservation Failed", ex);

            orderClient.updateOrderStatus(orderId, "CANCELLED");

            return "Order Cancelled: Inventory Reservation Failed";
        }

        // STEP 3: Process Payment
        try {

            log.info("Processing Payment");

            PaymentResponse paymentResponse =
                    paymentClient.makePayment(orderResponse);

            if (paymentResponse == null ||
                    !"Payment_Success".equals(paymentResponse.getStatus())) {

                throw new RuntimeException("Payment Failed");
            }

            orderClient.updateOrderStatus(orderId, "CONFIRMED");

            log.info("Payment Successful. Order Confirmed");

            return "Order Placed Successfully";

        } catch (RuntimeException ex) {

            log.error("Payment Failed", ex);

            // STEP 4: Compensation - Release Inventory
            try {

                log.warn("Releasing Reserved Inventory");

                inventoryClient.releaseInventory(request);

                orderClient.updateOrderStatus(orderId, "CANCELLED");

                log.info("Compensation Completed Successfully");

                return "Payment Failed. Inventory Released. Order Cancelled";

            } catch (RuntimeException compensationException) {

                log.error("Inventory Compensation Failed",
                        compensationException);

                return "Payment Failed. Manual Recovery Required for Order: "
                        + orderId;
            }
        }
    }
}
