package com.example;

import com.example.domain.PaymentType;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;


@Component
public class PaymentServiceRouter {
    private final Map<PaymentType, PaymentService> router = new EnumMap<>(PaymentType.class);
    @Autowired
    PaymentServiceRouter(List<PaymentService> services) {
        for (PaymentService service : services) {
            for (PaymentType t : service.supportedPaymentTypes()) {
                if (router.containsKey(t)) {
                    throw new IllegalStateException("Multiple services registered for type=" + t);
                }
                router.put(t, service);
            }
        }

    }

    public PaymentService forType(PaymentType type) {
        PaymentService s = router.get(type);
        if (s == null) throw new IllegalArgumentException("no payment service for type=" + type);
        return s;
    }


    public Set<PaymentType> supportedTypes() {
        return Collections.unmodifiableSet(router.keySet());
    }
}
