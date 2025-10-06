package com.zosh.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PatchExchange;

import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import com.zosh.domain.PaymentMethod;
import com.zosh.model.PaymentOrder;
import com.zosh.payload.dto.BookingDTO;
import com.zosh.payload.dto.UserDTO;
import com.zosh.response.PaymentLinkResponse;
import com.zosh.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

	@Autowired
	private PaymentService  paymentService;
	
	@PostMapping("/create")
	public ResponseEntity<PaymentLinkResponse>createPaymentLink(
			@RequestBody BookingDTO booking,
			@RequestParam PaymentMethod paymentMethod) throws StripeException, Exception{
		
		UserDTO user=new UserDTO();
		user.setFullName("Ashok");
		user.setEmail("ashok@gmail.com");
        user.setId(1L);
        
        PaymentLinkResponse res=paymentService.createOrder(user, booking, paymentMethod);
        
        return ResponseEntity.ok(res);
	}
	@GetMapping("/{paymentOrderId}")
	public ResponseEntity<PaymentOrder>getPaymentOrderById(
			@PathVariable Long paymentOrderId) throws Exception{
		
        
        PaymentOrder res=paymentService.getPaymentOrderById(paymentOrderId);
        
        return ResponseEntity.ok(res);
	}
	@PatchMapping("/procced")
	public ResponseEntity<Boolean> procedPayment(
			@RequestParam String paymentId,
			@RequestParam String paymentLinkId) throws Exception{
		
		PaymentOrder paymentOrder=paymentService.getPaymentOrderByPaymentId(paymentId);
        
        Boolean res=paymentService.proceedPayment(paymentOrder, paymentId, paymentLinkId);
        
        return ResponseEntity.ok(res);
	}
	
	
}
