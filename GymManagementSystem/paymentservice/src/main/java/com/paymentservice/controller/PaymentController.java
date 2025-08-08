package com.paymentservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.paymentservice.entity.PaymentDetails;
import com.paymentservice.entity.PaymentStatus;
import com.paymentservice.service.PaymentService;

@RestController
@RequestMapping("/payments")
@CrossOrigin("http://localhost:4200")
public class PaymentController {

    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }
  
    @PostMapping("/add")
    public ResponseEntity<PaymentDetails> createPayment(@RequestBody PaymentDetails payment) {
        PaymentDetails createdPayment = paymentService.createPayment(payment);
        return ResponseEntity.ok(createdPayment);
    }

    @GetMapping("/{paymentId}/status/{userId}/{packageId}")
    public ResponseEntity<PaymentStatus> getPaymentStatus(
            @PathVariable String paymentId,
            @PathVariable Long userId,
            @PathVariable Long packageId) {
 
        PaymentStatus status = paymentService.getPaymentStatus(paymentId, userId, packageId);
        return ResponseEntity.ok(status);
    }

}
