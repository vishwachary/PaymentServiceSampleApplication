package com.example;

import com.example.client.PaymentClient;
import com.example.domain.PaymentRequest;
import com.example.domain.PaymentResponse;
import com.example.domain.PaymentType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(exclude = {org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class})
@EnableFeignClients
public class PaymentServiceSampleApplication implements CommandLineRunner {

    @Autowired
    private PaymentClient paymentClient;

    public static void main(String[] args) {
        SpringApplication.run(PaymentServiceSampleApplication.class, args);
    }


    @Override
    public void run(String... args) throws Exception {
        System.out.println("[CLIENT] Invoking Payment Service via Feign...");
         Thread.sleep(5000L);
        PaymentRequest req = new PaymentRequest();
        req.type = PaymentType.CREDIT_CARD;
        req.paymentId = "demo-001";
        req.userId = "user-100";
        req.amount = 199.99;

      //  PaymentResponse res = paymentClient.makePayment(req);
      //  System.out.println("[CLIENT] Response: " + res);
    }
}
