package com.zosh.service.impl;

import java.util.Map;

import org.json.JSONObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.stripe.Stripe;
import com.stripe.model.billingportal.Session;
import com.stripe.param.checkout.SessionCreateParams;
import com.zosh.domain.PaymentMethod;
import com.zosh.domain.PaymentOrderStatus;
import com.zosh.model.PaymentOrder;
import com.zosh.payload.dto.BookingDTO;
import com.zosh.payload.dto.UserDTO;
//import com.zosh.payload.response.PaymentLinkResponse;
import com.zosh.repo.PaymentOrderRepository;
import com.zosh.response.PaymentLinkResponse;
import com.zosh.service.PaymentService;

import netscape.javascript.JSObject;

@Service
public class paymentServiceImpl implements PaymentService{

	@Autowired
	private PaymentOrderRepository paymentOrderRepo;
	
	@Value("${stripe.api.key}")
	private String stripeSecretKey;
	
	@Value("${razorpay.api.key}")
	private String razorpayApiKey;
	
	@Value("${razorpay.api.secret}")
	private String razorpayApiSecret;
	
	
	@Override
	public PaymentLinkResponse createOrder(UserDTO user, 
			BookingDTO booking, 
			PaymentMethod paymentMethod) throws Exception {
		// TODO Auto-generated method stub
		
		Long amount=(long)booking.getTotalPrice();
		
		PaymentOrder order=new PaymentOrder();
		order.setAmount(amount);
		order.setPaymentMethod(paymentMethod);
		order.setBookingId(booking.getId());
		order.setSalonId(booking.getSalonId());
		PaymentOrder savedOrder=paymentOrderRepo.save(order);
		
		com.zosh.response.PaymentLinkResponse paymentLinkResponse=new PaymentLinkResponse();
		
		if(paymentMethod.equals(paymentMethod.RAZORPAY))
				{
			PaymentLink payment=createRazorpayPaymentLink(user, savedOrder.getAmount(),
					savedOrder.getId());
			
			String paymentUrl=payment.get("short_url");
			
			String paymentUrlId=payment.get("id");
			paymentLinkResponse.setPayment_link_url(paymentUrl);
			
			savedOrder.setPaymentLinkId(paymentUrlId);
				paymentOrderRepo.save(savedOrder);
				
				}else {
					String paymentUrl=createStripePaymentLink(user,
							savedOrder.getAmount(),
							savedOrder.getId());
					
					paymentLinkResponse.setPayment_link_url(paymentUrl);
				}
		
		return paymentLinkResponse;
	}

	@Override
	public PaymentOrder getPaymentOrderById(Long id) throws Exception {
		// TODO Auto-generated method stub
	
		PaymentOrder paymentOrder=paymentOrderRepo.findById(id).orElse(null);
		
		if(paymentOrder==null) {
			throw new Exception("payment order not found");
		}
		return paymentOrder;
	}

	@Override
	public PaymentOrder getPaymentOrderByPaymentId(String paymentId) {
		// TODO Auto-generated method stub
		return paymentOrderRepo.findByPaymentLinkId(paymentId);
		
	}

	@Override
	public PaymentLink createRazorpayPaymentLink(UserDTO user,
			Long Amount, 
			Long orderId) throws RazorpayException {
             
		Long amount=Amount*100;
	
			RazorpayClient razorpay=new RazorpayClient(razorpayApiKey,razorpayApiSecret);
	
			//JSONObject razorpay=new RazorpayClient(razorpayApiKey,razorpayApiSecret);
			
			JSONObject paymentLinkRequest=new JSONObject();
			paymentLinkRequest.put("amount", amount);
			paymentLinkRequest.put("currency", "INR");
			
			JSONObject customer=new JSONObject();
			customer.put("name",user.getFullName());
			customer.put("email", user.getEmail());
			paymentLinkRequest.put("cutomer", customer);
			
			JSONObject notify=new JSONObject();
			notify.put("email", true);
			
			paymentLinkRequest.put("notify", notify);
			
			paymentLinkRequest.put("reminder_enable", true);
			
			paymentLinkRequest.put("callback_url", "http://localhost9094/payment-sucess/"+orderId);
			
			paymentLinkRequest.put("callback", "get");
			
       return razorpay.paymentLink.create(paymentLinkRequest);
       
		
			
			
	}

	@Override
	public String createStripePaymentLink(UserDTO user, Long amount, Long orderId) throws Exception {
		// TODO Auto-generated method stub
		
		Stripe.apiKey=stripeSecretKey;
		
	        SessionCreateParams params=SessionCreateParams.builder()
		      .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
	        		.setMode(SessionCreateParams.Mode.PAYMENT)
		         .setSuccessUrl("http://localhost:9094/payment-success/"+orderId)
		         .setCancelUrl("http://localhost:9094/payment-cancle")
		        .addLineItem(SessionCreateParams.LineItem.builder()
		        		.setQuantity(1L)
		        		.setPriceData(SessionCreateParams.LineItem.PriceData.builder()
		        				.setCurrency("usd")
		        				.setUnitAmount(amount*100)
		        				.setProductData(SessionCreateParams
		        						.LineItem.PriceData.ProductData
		        						.builder().setName("salon appointment booking").build())
		        				.build()).build())
		                 .build();
		        		 
		
		
		                      Session session =Session.create((Map<String, Object>) params);
		                      
		                      return session.getUrl();
		
	
	}

	@Override
	public Boolean proceedPayment(PaymentOrder paymentOrder, 
			String paymentId, String paymentLinkId) throws RazorpayException{
		
		if(paymentOrder.getStatus().equals(PaymentOrderStatus.PENDING)) {
			if(paymentOrder.getPaymentMethod().equals(PaymentMethod.RAZORPAY)) {
			
				RazorpayClient razorpay=new RazorpayClient(razorpayApiKey,razorpayApiSecret);
		Payment payment=razorpay.payments.fetch(paymentId);
		
		Integer amount=payment.get("amount");
		String status=payment.get("status");
		
		if(status.equals("capture")) {
			paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
			paymentOrderRepo.save(paymentOrder);
			
			return true;
			
		}
		return false;
		
			}else {
				paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
				paymentOrderRepo.save(paymentOrder);
				return true;
		}
		
	}
		
		return false;
	}

}
