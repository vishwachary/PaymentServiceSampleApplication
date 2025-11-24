package com.example.domain;

public enum PaymentType {
    CREDIT_CARD("credit_card"),
    PAY_PAL("paypal"),
    UPI("upi"),
    BANK_TRANSFER("bank_transfer");


    PaymentType(String creditCard) {
    }
}
