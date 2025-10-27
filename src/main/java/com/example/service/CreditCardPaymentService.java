package com.example.service;

import com.example.PaymentService;
import com.example.domain.PaymentRequest;
import com.example.domain.PaymentResponse;
import com.example.domain.PaymentType;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;
import java.util.Set;

@Service
public class CreditCardPaymentService implements PaymentService {


    @Override
    public Set<PaymentType> supportedPaymentTypes() {
        return Collections.singleton(PaymentType.CREDIT_CARD);
    }

    @Override
    public PaymentResponse process(PaymentRequest request) {
        String pre = PaymentService.logPrefix(request);
        Optional<String> v = validate(request);
        if (v.isPresent()) {
            System.out.println(pre + " CreditCard: validation failed: " + v.get());
            return PaymentResponse.failure(request.paymentId, "validation:" + v.get());
        }
// Simulate processing
        System.out.println(pre + " CreditCard: authorizing card for amount=" + request.amount);
// business logic here - external HTTP calls, 3rd party SDKs, etc.
        System.out.println(pre + " CreditCard: captured payment and stored transaction (simulated)");
        return PaymentResponse.success(request.paymentId, "charged via credit card");
    }
}
