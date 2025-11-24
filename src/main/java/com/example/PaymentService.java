package com.example;

import com.example.domain.PaymentRequest;
import com.example.domain.PaymentResponse;
import com.example.domain.PaymentType;

import java.util.Optional;
import java.util.Set;


public interface PaymentService {

    /**
     * The payment types this service supports. A provider can return multiple types.
     */
    Set<PaymentType> supportedPaymentTypes();


    /**
     * Process payment request and return a response (synchronous for this sample).
     * In a real system this might return a Future/Mono/CompletableFuture when async.
     */
    PaymentResponse process(PaymentRequest request);


    /**
     * Default validation that runs for all implementations unless overridden.
     */
    default Optional<String> validate(PaymentRequest request) {
        if (request == null) return Optional.of("request.null");
        if (request.amount <= 0) return Optional.of("amount.must.be.positive");
        if (request.paymentId == null || request.paymentId.isBlank()) return Optional.of("paymentId.required");
        return Optional.empty();
    }


    /**
     * Static helper to build a consistent log prefix or response template.
     */
    static String logPrefix(PaymentRequest r) {

        return "[paymentId:" + (r == null ? "-" : r.paymentId) + "]";
    }
}
