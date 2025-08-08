package com.paymentservice.service;

import java.time.LocalDate;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Membership.entity.Membership;
import com.paymentservice.DTO.UserDto;
import com.paymentservice.entity.PaymentDetails;
import com.paymentservice.entity.PaymentStatus;
import com.paymentservice.feign.MembershipFeignClient;
import com.paymentservice.feign.UserFeignClient;
import com.paymentservice.repository.PaymentRepository;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentService {

	private final PaymentGateway paymentGateway;
	private final PaymentRepository paymentRepository;
	private final RazorpayClient razorpayClient;
	private final UserFeignClient userFeignClient;
	private final MembershipFeignClient membershipFeignClient;

	@Autowired
	public PaymentService(PaymentGateway paymentGateway, PaymentRepository paymentRepository,
			MembershipFeignClient membershipFeignClient, UserFeignClient userFeignClient,
			RazorpayClient razorpayClient) {
		this.paymentGateway = paymentGateway;
		this.paymentRepository = paymentRepository;
		this.membershipFeignClient = membershipFeignClient;
		this.userFeignClient = userFeignClient;
		this.razorpayClient = razorpayClient;
	}

	public PaymentDetails createPayment(PaymentDetails paymentDetails) {
		try {
			// Fetch user
			UserDto user = userFeignClient.getByUserId(paymentDetails.getUserId());
			if (user == null) {
				throw new RuntimeException("User not found with id: " + paymentDetails.getUserId());
			}

			// Generate a unique reference_id
			String referenceId = "UID" + paymentDetails.getUserId() + "_PID" + paymentDetails.getPackageId() + "_"
					+ System.currentTimeMillis();

			// Build Razorpay payment link request
			JSONObject options = new JSONObject();
			options.put("amount", paymentDetails.getAmount() * 100); // in paise
			options.put("currency", "INR");
			options.put("description", "Payment for Gym Package ID: " + paymentDetails.getPackageId());
			options.put("reference_id", referenceId);
			options.put("callback_url", "http://localhost:8085/payments/callback");
			options.put("callback_method", "get");

			JSONObject customer = new JSONObject();
			customer.put("contact", user.getPhone());
			customer.put("name", user.getName());
			customer.put("email", user.getEmail());
			options.put("customer", customer);

			// 🔗 Create Razorpay payment link
			PaymentLink paymentLink = razorpayClient.paymentLink.create(options);

			//  Save details
			paymentDetails.setPaymentId(paymentLink.get("id"));
			paymentDetails.setPaymentUrl(paymentLink.get("short_url"));
			paymentDetails.setStatus(PaymentStatus.INITIATED);
			paymentDetails.setPaymentDate(LocalDate.now());

			return paymentRepository.save(paymentDetails);

		} catch (RazorpayException e) {
			throw new RuntimeException("Error creating Razorpay Payment Link", e);
		}
	}

	public PaymentStatus getPaymentStatus(String paymentId, Long userId, Long packageId) {
	    // Step 1: Retrieve payment details from the database
	    PaymentDetails payment = paymentRepository.findByUserIdAndPackageId(userId, packageId)
	        .orElseThrow(() -> new RuntimeException("Payment not found for user " + userId + " and package " + packageId));

	    // Step 2: Get the current payment status from the payment gateway
	    PaymentStatus status = paymentGateway.getStatus(paymentId, packageId.toString());
//	    PaymentStatus status  = payment.getStatus();

	    // Step 3: Update and save the payment record
	    payment.setStatus(PaymentStatus.SUCCESS);
	    payment.setPaymentId(paymentId);
	    paymentRepository.save(payment);

	    // Step 4: If payment is successful, attempt to enroll the user in the membership
	    if (status == PaymentStatus.SUCCESS) {
	        try {
	        	log.info("Payment success??????");
	        	
	            Membership response = membershipFeignClient.enrollUser(userId, packageId);
	            log.info("success or not");
	            System.out.println("Enrollment response: " + response);
	        } catch (Exception e) {
	            e.printStackTrace(); // Consider replacing with a logger
	            throw new RuntimeException(
	                "Payment succeeded (ID: " + paymentId + ") but enrollment failed for user " + userId + " and package " + packageId,
	                e
	            );
	        }
	    }

	    // Step 5: Return the final payment status
	    return status;
	}

 
}
