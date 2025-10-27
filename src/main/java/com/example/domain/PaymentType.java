package com.example.domain;

public enum PaymentType {
    CREDIT_CARD("credit_card"),
    PAYPAL("paypal"),
    UPI("upi"),
    BANK_TRANSFER("bank_transfer"),
    ;

    PaymentType(String creditCard) {
    }
}
