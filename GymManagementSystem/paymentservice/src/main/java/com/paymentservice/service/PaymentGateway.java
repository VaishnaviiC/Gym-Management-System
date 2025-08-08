package com.paymentservice.service;

import org.json.JSONObject;
import org.springframework.stereotype.Component;


import com.paymentservice.entity.PaymentStatus;
import com.razorpay.PaymentLink;

@Component
public interface PaymentGateway {
    // Get payment status by paymentId and packageId (or userId if needed)
    PaymentStatus getStatus(String paymentId, String packageId);
}
