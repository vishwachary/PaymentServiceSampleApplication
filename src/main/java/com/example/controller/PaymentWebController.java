package com.example.controller;

import com.example.client.PaymentClient;
import com.example.domain.PaymentRequest;
import com.example.domain.PaymentResponse;
import com.example.domain.PaymentType;
import com.example.dto.OrderDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

@Controller
public class PaymentWebController {


    @Autowired
    PaymentController paymentController;

    @Autowired
    PaymentClient paymentClient;

    public static final String SUCCESS_URL = "pay/success";
    public static final String CANCEL_URL = "pay/cancel";

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @PostMapping("/pay")
    public String payment(@ModelAttribute("order") OrderDto order) {
        PaymentRequest req = new PaymentRequest();
        req.paymentId = UUID.randomUUID().toString(); // unique for idempotency
        req.userId = "user-100"; // from SSO later
        req.amount = order.getAmount();
        req.type = PaymentType.CREDIT_CARD; // or map from UI dropdown

        System.out.println("[WEB] Sending payment: " + req);

        PaymentResponse res = paymentClient.makePayment(req);

        if (res.status.equals("success")) {
            return "redirect:/success?pid=" + res.paymentId;
        } else {
            return "redirect:/error?msg=" + res.message;
        }
    }

    @GetMapping(value = CANCEL_URL)
    public String cancelPay() {
        return "cancel";
    }

    @GetMapping(value = SUCCESS_URL)
    public String paymentSuccess(@RequestParam("pid") String paymentId, Model model) {
        model.addAttribute("paymentId", paymentId);
        return "success";
    }

    @GetMapping("/error")
    public String paymentError(@RequestParam("msg") String message, Model model) {
        model.addAttribute("message", message);
        return "error";
    }

}
