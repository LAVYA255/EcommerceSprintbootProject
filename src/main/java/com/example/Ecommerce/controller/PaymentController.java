package com.example.Ecommerce.controller;

import com.example.Ecommerce.dto.PaymentRequest;
import com.example.Ecommerce.dto.RazorpayPaymentResponse;
import com.example.Ecommerce.service.PaymentService;
import com.razorpay.RazorpayException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/razorpay/create")
    public RazorpayPaymentResponse createRazorpay(@RequestBody PaymentRequest req) throws RazorpayException {
        return paymentService.createRazorpayPayment(req.getOrderId(), req.getAmount());
    }
}
