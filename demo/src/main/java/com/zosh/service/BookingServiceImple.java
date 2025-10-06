package com.zosh.service;

import java.time.LocalDate;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.jpa.repository.query.EqlParser.Datetime_expressionContext;
import org.springframework.stereotype.Service;

import com.zosh.domain.BookingStatus;
import com.zosh.domain.SalonReport;
import com.zosh.model.Booking;
import com.zosh.payload.dto.BookingRequest;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.payload.dto.ServiceDTO;
import com.zosh.payload.dto.UserDTO;
import com.zosh.repo.Bookingrepository;

@Service
public class BookingServiceImple implements BookingService{

	@Autowired
	private Bookingrepository bookingRepository;
	
	
	@Override
	public Booking createBooking(BookingRequest booking,
			UserDTO user, SalonDTO salon, 
			Set<ServiceDTO> serviceDTOsSet) throws Exception {
		
		int totalDuration = serviceDTOsSet.stream()
				.mapToInt(ServiceDTO::getDuration)
				.sum();
		LocalDateTime bookingstartTime=booking.getStartTime();
		LocalDateTime bookingEndTime=bookingstartTime.plusMinutes(totalDuration);
		
		Boolean isSlotAvailable =isTimeSlotAvailable(salon, bookingstartTime, bookingEndTime);
		int totalPrice=serviceDTOsSet.stream()
				.mapToInt(ServiceDTO::getPrice).sum();
		
		Set<Long>idList=serviceDTOsSet.stream()
				.map(ServiceDTO::getId)
				.collect(Collectors.toSet());
		
		Booking newBooking=new Booking();
		newBooking.setCustomerId(user.getId());
		newBooking.setSalonId(salon.getId());
		newBooking.setServiceIds(idList);
		newBooking.setStatus(BookingStatus.PENDING);
		newBooking.setStartTime(bookingstartTime);
		newBooking.setEndTime(bookingEndTime);
        newBooking.setTotalPrice(totalPrice);		
		
		return bookingRepository.save(newBooking);
	}
       public Boolean isTimeSlotAvailable(SalonDTO salonDTO,
    		   LocalDateTime bookingStartTime,
    		   LocalDateTime bookingEndTime) throws Exception {
    	   
    	   List<Booking>existingBookings=getBookingBySalon(salonDTO.getId());
    	   
    	LocalDateTime salonOpenTime=salonDTO.getOpenTime()
    			.atDate(bookingStartTime.toLocalDate());
    	LocalDateTime salonCloseTime=salonDTO.getCloseTime()
    			.atDate(bookingStartTime.toLocalDate());
    	
    	if(bookingStartTime.isBefore(salonOpenTime)
    		|| bookingEndTime.isAfter(salonCloseTime)){
    			throw new Exception("Booking time must be salon's working hours");
    			
    		}
    	
    	for(Booking existingBooking:existingBookings){
    		LocalDateTime existingBookingStartTime=existingBooking.getStartTime();
    		LocalDateTime existingBookingEndTime=existingBooking.getEndTime();
    		
    		if(bookingStartTime.isBefore(existingBookingEndTime)&& bookingEndTime.isAfter(existingBookingStartTime)
    				) {
    			
    			throw new Exception("slot not available choose diff time..");
    			
    		}
    		if(bookingStartTime.isEqual(bookingStartTime)
    				|| bookingEndTime.isEqual(bookingEndTime)) {
    			
    			throw new Exception("slot not avaialble choose diff time");
    		}
    		
    	}
    	
    	   return true;
    	   
    	   
       }
	@Override
	public List<Booking> getBookingByCustomer(Long customerId) {
		// TODO Auto-generated method stub
		return bookingRepository.findByCustomerId(customerId);
	}

	@Override
	public List<Booking> getBookingBySalon(Long salonId) {
		// TODO Auto-generated method stub
		return bookingRepository.findByCustomerId(salonId);
	}

	@Override
	public Booking getBookingById(Long id) throws Exception {
		// TODO Auto-generated method stub
		Booking booking=bookingRepository.findById(id).orElse(null);
		if(booking==null) {
			throw new Exception("booking not found");
		}
		
		return booking;
	}

	@Override
	public Booking updateBooking(Long bookingId, BookingStatus status) throws Exception {
		// TODO Auto-generated method stub
	
		Booking booking=getBookingById(bookingId);
		booking.setStatus(status);
		
		
		return bookingRepository.save(booking);
	}

	@Override
	public List<Booking> getBookingsByDate(LocalDate date, Long salonId) {
		// TODO Auto-generated method stub
		List<Booking>allBookings=getBookingBySalon(salonId);
		if(date==null) {
			return allBookings;
		}
		return allBookings.stream()
		.filter(booking-> isSameDate(booking.getStartTime(),date) ||
				isSameDate(booking.getEndTime(),date)).collect(
						Collectors.toList());
		
		
	}

	private boolean isSameDate(LocalDateTime dateTime, LocalDate date) {
		// TODO Auto-generated method stub
		
		return dateTime.toLocalDate().isEqual(date);
		
		
	}
	@Override
	public SalonReport getSalonReport(Long salonId) {
		// TODO Auto-generated method stub
	
		List<Booking>bookings=getBookingBySalon(salonId);
		
		int totalEarnings=bookings.stream()
				.mapToInt(Booking::getTotalPrice)
				.sum();
		Integer totalBooking=bookings.size();
		List<Booking>cancelledBookings=bookings.stream()
				.filter(booking ->booking.getStatus().equals(BookingStatus.CANCELED))
				.collect(Collectors.toList());
		
		Double totalRefund=cancelledBookings.stream()
				.mapToDouble(Booking::getTotalPrice)
				.sum();
		
		SalonReport report=new SalonReport();
		report.setSalonId(salonId);
		report.setCancelledBookings(totalBooking);
		report.setTotalBookings(totalEarnings);
		report.setTotalEarnings(totalEarnings);
		report.setTotalRefund(totalRefund);
		report.setTotalBookings(totalBooking);
		
		
		return report;
	}

}
