package com.example.client;

import com.example.domain.PaymentRequest;
import com.example.domain.PaymentResponse;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "payment-service", url = "http://localhost:9094")
public interface PaymentClient {

    @PostMapping("/api/v1/pay")
    PaymentResponse makePayment(@RequestBody PaymentRequest request);



}
