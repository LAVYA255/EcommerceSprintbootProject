package com.example.Ecommerce.service;

import com.example.Ecommerce.dto.RazorpayPaymentResponse;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final RazorpayClient razorpayClient;

    @Value("${razorpay.keyId}")
    private String razorpayKeyId;

    public PaymentService(RazorpayClient razorpayClient) {
        this.razorpayClient = razorpayClient;
    }

    private int toPaise(Double amount) {
        return (int) Math.round(amount * 100);
    }

    public RazorpayPaymentResponse createRazorpayPayment(String orderId, Double amount) throws RazorpayException {

        // 1) Create Razorpay Order
        JSONObject req = new JSONObject();
        req.put("amount", toPaise(amount));
        req.put("currency", "INR");
        req.put("receipt", "rcpt_" + orderId);
        req.put("payment_capture", 1);

        com.razorpay.Order razorpayOrder = razorpayClient.orders.create(req);
        String razorpayOrderId = razorpayOrder.get("id");

        // 2) Build response for frontend
        RazorpayPaymentResponse response = new RazorpayPaymentResponse();
        response.setOrderId(orderId);
        response.setAmount(amount);
        response.setStatus("CREATED");
        response.setRazorpayOrderId(razorpayOrderId);
        response.setPaymentId(null);

        // 3) Send key for Razorpay checkout
        response.setKey(razorpayKeyId);

        return response;
    }
}
