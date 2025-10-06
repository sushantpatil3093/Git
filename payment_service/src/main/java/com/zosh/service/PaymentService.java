package com.zosh.service;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.zosh.domain.PaymentMethod;
import com.zosh.model.PaymentOrder;
import com.zosh.payload.dto.BookingDTO;
import com.zosh.payload.dto.UserDTO;
import com.zosh.response.PaymentLinkResponse;

public interface PaymentService {

    PaymentLinkResponse createOrder(UserDTO user,
    		BookingDTO booking,
    		PaymentMethod paymentMethod) throws RazorpayException, Exception;
    
    PaymentOrder getPaymentOrderById(Long id) throws Exception;
    
    PaymentOrder getPaymentOrderByPaymentId(String paymentId) throws Exception;
    
    PaymentLink createRazorpayPaymentLink(UserDTO user,
    		Long amount,
    		Long orderId) throws RazorpayException;
    
    String createStripePaymentLink(UserDTO user,
    		Long amount,
    		Long orderId) throws Exception;
    
    
	Boolean proceedPayment(PaymentOrder paymentOrder,String paymentId,
			String paymentLinkId) throws RazorpayException;
}
