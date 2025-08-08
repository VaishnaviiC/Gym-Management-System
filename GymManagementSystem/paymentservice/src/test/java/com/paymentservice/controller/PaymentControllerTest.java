//
//package com.paymentservice.controller;
//
//import static org.mockito.Mockito.*;
//import static org.assertj.core.api.Assertions.assertThat;
//
//import com.paymentservice.entity.PaymentDetails;
//import com.paymentservice.entity.PaymentStatus;
//import com.paymentservice.service.PaymentService;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.http.ResponseEntity;
//
//public class PaymentControllerTest {
//
//	@Mock
//	private PaymentService paymentService;
//
//	@InjectMocks
//	private PaymentController paymentController;
//
//	@BeforeEach
//	void setUp() {
//		MockitoAnnotations.openMocks(this);
//	}
//
//	@Test
//	void testCreatePayment() {
//		PaymentDetails input = new PaymentDetails();
//		input.setUserId(1L);
//		input.setPackageId(2L);
//		input.setAmount(1500.0);
//		input.setPaymentMode("UPI");
//
//		PaymentDetails saved = new PaymentDetails();
//		saved.setId(100L);
//		saved.setUserId(1L);
//		saved.setPackageId(2L);
//		saved.setAmount(1500.0);
//		saved.setPaymentMode("UPI");
//		saved.setPaymentUrl("https://rzp.io/rzp/abc123");
//		saved.setStatus(PaymentStatus.INITIATED);
//
//		when(paymentService.createPayment(input)).thenReturn(saved);
//
//		ResponseEntity<PaymentDetails> response = paymentController.createPayment(input);
//
//		assertThat(response).isNotNull();
//		assertThat(response.getBody()).isEqualTo(saved);
//		verify(paymentService).createPayment(input);
//	}
//
//	@Test
//	void testGetPaymentStatus() {
//		String paymentId = "plink_abc123";
//		Long packageId = 2L;
//		PaymentStatus expectedStatus = PaymentStatus.SUCCESS;
//
//		when(paymentService.getPaymentStatus(paymentId, packageId)).thenReturn(expectedStatus);
//
//		ResponseEntity<PaymentStatus> response = paymentController.getPaymentStatus(paymentId, packageId);
//
//		assertThat(response).isNotNull();
//		assertThat(response.getBody()).isEqualTo(expectedStatus);
//		verify(paymentService).getPaymentStatus(paymentId, packageId);
//	}
//}
