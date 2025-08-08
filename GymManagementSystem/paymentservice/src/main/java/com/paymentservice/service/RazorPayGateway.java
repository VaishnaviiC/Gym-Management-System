package com.paymentservice.service;

import com.paymentservice.entity.PaymentStatus;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.PaymentLink;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RazorPayGateway implements PaymentGateway {

    private final RazorpayClient razorpayClient;

    @Autowired
    public RazorPayGateway(RazorpayClient razorpayClient) {
        this.razorpayClient = razorpayClient;
    }

    @Override
    public PaymentStatus getStatus(String paymentLinkId, String unused) {
        try {
            // Use paymentLink instead of payments
            PaymentLink paymentLink = razorpayClient.paymentLink.fetch(paymentLinkId);
            String status = paymentLink.get("status"); // status can be created, paid, cancelled

            return switch (status) {
                case "paid" -> PaymentStatus.SUCCESS;
                case "cancelled" -> PaymentStatus.FAILURE;
                case "created" -> PaymentStatus.INITIATED;
                default -> PaymentStatus.INITIATED;
            };

        } catch (RazorpayException e) {
            throw new RuntimeException("Unable to fetch the payment link status", e);
        }
    }
}
