package com.payment_service.controller;

import com.payment_service.dto.PaymentRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Random;

@RequestMapping("/payments")
public class PaymentController {

    @PostMapping
    public ResponseEntity<String> makePayment(
            @RequestBody PaymentRequest request
    ){
        boolean paymentSuccess = new Random().nextBoolean();

        if(paymentSuccess){
            return ResponseEntity.ok(
                    "Payment_Success"
            );
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Payment_Failed");
    }
}

