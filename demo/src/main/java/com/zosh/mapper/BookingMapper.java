package com.zosh.mapper;

import com.zosh.model.Booking;
import com.zosh.payload.dto.BookingDTO;

public class BookingMapper {

	public static BookingDTO toDTO(Booking booking) {
		
		BookingDTO bookingDTO=new BookingDTO();
		bookingDTO.setId(booking.getId());
		bookingDTO.setCustomerId(booking.getCustomerId());
		bookingDTO.setStatus(booking.getStatus());
		bookingDTO.setEndTime(booking.getEndTime());
		bookingDTO.setStartTime(booking.getStartTime())
		;
		bookingDTO.setSalonId(booking.getSalonId());
		
		
		return bookingDTO;
		
	}
}
