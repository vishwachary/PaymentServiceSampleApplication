package com.example.domain;

import java.util.HashMap;
import java.util.Map;

public class PaymentRequest {
    public PaymentType type;
    public String paymentId;
    public String userId;
    public double amount;
    public Map<String, String> metadata = new HashMap<>();

    @Override
    public String toString() {
        return "PaymentRequest{" +
                "type=" + type +
                ", paymentId='" + paymentId + '\'' +
                ", userId='" + userId + '\'' +
                ", amount=" + amount +
                ", metadata=" + metadata +
                '}';
    }
}
