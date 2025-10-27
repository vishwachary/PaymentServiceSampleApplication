package com.example.controller;

import com.example.PaymentService;
import com.example.PaymentServiceRouter;
import com.example.domain.PaymentRequest;
import com.example.domain.PaymentResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class CreditCardPaymentController {

       private final PaymentServiceRouter router;

    public CreditCardPaymentController(PaymentServiceRouter router) {
        this.router = router;
    }

    @PostMapping("/pay")
    public PaymentResponse pay(@RequestBody PaymentRequest request) {
        System.out.println("[API] Received payment request: " + request);
        try {
            PaymentService svc = router.forType(request.type);
            PaymentResponse r = svc.process(request);
            System.out.println("[API] Response: " + r);
            return r;
        } catch (Exception ex) {
            System.out.println("[API] Error handling payment: " + ex.getMessage());
            return PaymentResponse.failure(request == null ? "-" : request.paymentId, "internal.error: " + ex.getMessage());
        }
    }
}
