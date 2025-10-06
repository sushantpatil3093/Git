package com.zosh.model;

import com.zosh.domain.PaymentMethod;
import com.zosh.domain.PaymentOrderStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PaymentOrder {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@Column(nullable = false)
	private Long amount;
	
	@Column(nullable = false)
	private  PaymentOrderStatus status=PaymentOrderStatus.PENDING;
	
	@Column(nullable = false)
	private PaymentMethod paymentMethod;
	
	private String paymentLinkId;
	
	@Column(nullable = false)
	private Long bookingId;
	
	@Column(nullable = false)
	private Long salonId;

	public PaymentOrder() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PaymentOrder(Long id, Long amount, PaymentOrderStatus status, PaymentMethod paymentMethod,
			String paymentLinkId, Long bookingId, Long salonId) {
		super();
		this.id = id;
		this.amount = amount;
		this.status = status;
		this.paymentMethod = paymentMethod;
		this.paymentLinkId = paymentLinkId;
		this.bookingId = bookingId;
		this.salonId = salonId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getAmount() {
		return amount;
	}

	public void setAmount(Long amount) {
		this.amount = amount;
	}

	public PaymentOrderStatus getStatus() {
		return status;
	}

	public void setStatus(PaymentOrderStatus status) {
		this.status = status;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getPaymentLinkId() {
		return paymentLinkId;
	}

	public void setPaymentLinkId(String paymentLinkId) {
		this.paymentLinkId = paymentLinkId;
	}

	public Long getBookingId() {
		return bookingId;
	}

	public void setBookingId(Long bookingId) {
		this.bookingId = bookingId;
	}

	public Long getSalonId() {
		return salonId;
	}

	public void setSalonId(Long salonId) {
		this.salonId = salonId;
	}
	
	
}
