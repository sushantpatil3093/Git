package com.zosh.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import com.zosh.domain.BookingStatus;
import com.zosh.domain.SalonReport;
import com.zosh.model.Booking;
import com.zosh.payload.dto.BookingRequest;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.payload.dto.ServiceDTO;
import com.zosh.payload.dto.UserDTO;

public interface BookingService {

	Booking createBooking(BookingRequest booking,
			UserDTO
			 user,SalonDTO salon,
			 Set<ServiceDTO>serviceDTOsSet) throws Exception;
	
	
	List<Booking> getBookingByCustomer(Long customerId);
	List<Booking>getBookingBySalon(Long salonId);
	Booking getBookingById(Long id) throws Exception;
	Booking updateBooking(Long bookingId,BookingStatus status) throws Exception;
	List<Booking> getBookingsByDate(LocalDate date,Long salonId);
	SalonReport getSalonReport(Long salonId);
	}

