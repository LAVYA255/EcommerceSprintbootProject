package com.example.Ecommerce.dto;

public class RazorpayPaymentResponse {

    private String paymentId;        // your internal payment DB id
    private String orderId;          // your ecommerce order id
    private Double amount;           // total amount (not in paise)
    private String status;           // CREATED / PENDING / PAID etc.
    private String razorpayOrderId;  // Razorpay order reference
    private String key;              // Razorpay public key (for frontend checkout)

    public RazorpayPaymentResponse() {}

    public RazorpayPaymentResponse(String paymentId, String orderId, Double amount,
                                   String status, String razorpayOrderId, String key) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
        this.status = status;
        this.razorpayOrderId = razorpayOrderId;
        this.key = key;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRazorpayOrderId() {
        return razorpayOrderId;
    }

    public void setRazorpayOrderId(String razorpayOrderId) {
        this.razorpayOrderId = razorpayOrderId;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }
}
