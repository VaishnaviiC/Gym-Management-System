package com.paymentservice.controller;

import com.paymentservice.service.PaymentService;
import com.paymentservice.entity.PaymentStatus;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("http://localhost:4200")
public class PaymentCallbackController {

    private final PaymentService paymentService;

    @Autowired
    public PaymentCallbackController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/payments/callback")
    public ResponseEntity<String> handlePaymentCallback(
            @RequestParam("razorpay_payment_id") String paymentId,
            @RequestParam("razorpay_payment_link_reference_id") String referenceId,
            @RequestParam("razorpay_payment_link_status") String paymentLinkStatus,
            HttpServletRequest request) {

    	try {
    		 
            // ✅ Parse reference ID like: UID123_PID456_1723456789
 
            String[] parts = referenceId.split("_");
 
            if (parts.length < 2 || !parts[0].startsWith("UID") || !parts[1].startsWith("PID")) {
 
                return ResponseEntity.badRequest().body("Invalid reference ID format.");
 
            }
 
            Long userId = Long.parseLong(parts[0].substring(3)); // "UID123" → 123
 
            Long packageId = Long.parseLong(parts[1].substring(3)); // "PID456" → 456
 
            // ✅ Internally trigger getStatus and handle everything
 
            PaymentStatus status = paymentService.getPaymentStatus(paymentId, userId, packageId);
 
            return ResponseEntity.ok("Payment status updated to: " + status);
 
        } catch (Exception e) {
 
            e.printStackTrace();
 
            return ResponseEntity.status(500).body("Error updating payment status: " + e.getMessage());
 
        }
 
    }
 
}