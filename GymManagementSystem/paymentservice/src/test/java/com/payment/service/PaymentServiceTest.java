//package com.payment.service;
// 
//
//import com.paymentservice.DTO.UserDto;
//import com.paymentservice.entity.PaymentDetails;
//import com.paymentservice.entity.PaymentStatus;
//import com.paymentservice.feign.MembershipFeignClient;
//import com.paymentservice.feign.UserFeignClient;
//import com.paymentservice.repository.PaymentRepository;
//import com.paymentservice.service.PaymentGateway;
//import com.paymentservice.service.PaymentService;
//import com.razorpay.PaymentLink;
//import com.razorpay.RazorpayClient;
//import org.json.JSONObject;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.*;
// 
//import java.lang.reflect.Field;
//import java.util.List;
// 
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
// 
//class PaymentServiceTest {
// 
//	
// 
//	    @Mock
//	    private PaymentGateway paymentGateway;
// 
//	    @Mock
//	    private PaymentRepository paymentRepository;
// 
//	    @Mock
//	    private UserFeignClient userFeignClient;
// 
//	    @Mock
//	    private MembershipFeignClient membershipFeignClient;
// 
//	    @Mock(answer = Answers.RETURNS_DEEP_STUBS)
//	    private RazorpayClient razorpayClient;
// 
//	    @Mock
//	    private com.razorpay.PaymentLinkClient paymentLinkClient;
// 
//	    @Mock
//	    private PaymentLink mockedPaymentLink;
// 
//	    @InjectMocks
//	    private PaymentService paymentService;
// 
//	    @BeforeEach
//	    void setup() throws Exception {
//	        MockitoAnnotations.openMocks(this);
// 
//	        // Manually inject razorpayClient into PaymentService
//	        Field razorpayClientField = PaymentService.class.getDeclaredField("razorpayClient");
//	        razorpayClientField.setAccessible(true);
//	        razorpayClientField.set(paymentService, razorpayClient);
// 
//	        // Inject the mocked paymentLink into RazorpayClient
//	        Field paymentLinkField = RazorpayClient.class.getDeclaredField("paymentLink");
//	        paymentLinkField.setAccessible(true);
//	        paymentLinkField.set(razorpayClient, paymentLinkClient);
// 
//	        // Mock Razorpay link creation
//	        when(paymentLinkClient.create(any(JSONObject.class))).thenReturn(mockedPaymentLink);
//	        when(mockedPaymentLink.get("id")).thenReturn("plink_test123");
//	        when(mockedPaymentLink.get("short_url")).thenReturn("https://rzp.io/i/test123");
// 
//	        when(paymentRepository.save(any(PaymentDetails.class))).thenAnswer(invocation -> invocation.getArgument(0));
//	    }
// 
// 
//    @Test
//    void testCreatePayment_success() throws Exception {
//        // Setup mock user and payment
//        UserDto user = new UserDto(1L, "Tejal", "9876543210", "tejal@example.com");
//        PaymentDetails input = new PaymentDetails();
//        input.setUserId(1L);
//        input.setPackageId(2L);
//        input.setAmount(500.0);
//        input.setPaymentMode("UPI");
// 
//        when(userFeignClient.getByUserId(1L)).thenReturn(user);
//      when(razorpayClient.paymentLink.create(any(JSONObject.class))).thenReturn(mockedPaymentLink);
// 
//        when(mockedPaymentLink.get("id")).thenReturn("plink_test123");
//        when(mockedPaymentLink.get("short_url")).thenReturn("https://rzp.io/i/test123");
// 
//        when(paymentRepository.save(any(PaymentDetails.class))).thenAnswer(invocation -> invocation.getArgument(0));
// 
//        PaymentDetails result = paymentService.createPayment(input);
// 
//        assertNotNull(result);
//        assertEquals("plink_test123", result.getPaymentId());
//    }
//
// 
// 
//    @Test
//    void testGetPaymentStatus_success() {
//        PaymentDetails payment = new PaymentDetails();
//        payment.setPackageId(2L);
//        payment.setPaymentId("plink_test123");
//        payment.setStatus(PaymentStatus.INITIATED);
// 
//        when(paymentRepository.findByPackageId(2L)).thenReturn(List.of(payment));
//        when(paymentGateway.getStatus("plink_test123", "2")).thenReturn(PaymentStatus.SUCCESS);
//        when(paymentRepository.save(any(PaymentDetails.class))).thenAnswer(i -> i.getArgument(0));
// 
//        PaymentStatus status = paymentService.getPaymentStatus("plink_test123", 2L);
// 
//        assertEquals(PaymentStatus.SUCCESS, status);
//    }
// 
//    @Test
//    void testGetPaymentStatus_notFound() {
//        when(paymentRepository.findByPackageId(999L)).thenReturn(List.of());
// 
//        RuntimeException exception = assertThrows(RuntimeException.class, () ->
//                paymentService.getPaymentStatus("plink_invalid", 999L));
// 
//        assertTrue(exception.getMessage().contains("Payment not found for package ID"));
//    }
//}