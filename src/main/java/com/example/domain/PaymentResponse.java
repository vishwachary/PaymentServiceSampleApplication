package com.example.domain;

import java.time.Instant;

public class PaymentResponse {
public String paymentId;
public PaymentStatus status;
public String message;
public Instant processedAt;


public static PaymentResponse success(String paymentId, String message) {
PaymentResponse r = new PaymentResponse();
r.paymentId = paymentId;
r.status = PaymentStatus.SUCCESS;
r.message = message;
r.processedAt = Instant.now();
return r;
}


public static PaymentResponse failure(String paymentId, String message) {
PaymentResponse r = new PaymentResponse();
r.paymentId = paymentId;
r.status = PaymentStatus.FAILED;
r.message = message;
r.processedAt = Instant.now();
return r;
}


@Override
public String toString() {
return "PaymentResponse{" +
"paymentId='" + paymentId + '\'' +
", status=" + status +
", message='" + message + '\'' +
", processedAt=" + processedAt +
'}';
}
}