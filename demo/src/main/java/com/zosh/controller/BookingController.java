package com.zosh.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zosh.domain.BookingStatus;
import com.zosh.domain.SalonReport;
import com.zosh.mapper.BookingMapper;
import com.zosh.model.Booking;
import com.zosh.payload.dto.BookingDTO;
import com.zosh.payload.dto.BookingRequest;
import com.zosh.payload.dto.BookingSlotDTO;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.payload.dto.ServiceDTO;
import com.zosh.payload.dto.UserDTO;
import com.zosh.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

	@Autowired
	private BookingService bookingService;
	
	@PostMapping()
	public ResponseEntity<Booking> createbooking(
		@RequestParam Long salonId,
		@RequestBody BookingRequest bookingRequest) throws Exception{
			
		UserDTO user=new UserDTO();
		user.setId(1L);
		
		SalonDTO salon=new SalonDTO();
		salon.setId(salonId);
		
		salon.setOpenTime(LocalTime.now());
		salon.setCloseTime(LocalTime.now().plusHours(12));
		
		Set<ServiceDTO>serviceDTOSet=new HashSet<>();

		ServiceDTO serviceDTO=new ServiceDTO();
		serviceDTO.setId(1L);
		serviceDTO.setPrice(399);
		serviceDTO.setDuration(45);
		serviceDTO.setName("hair cut for men");
		
		serviceDTOSet.add(serviceDTO);
		
		Booking booking=bookingService.createBooking(bookingRequest, user, salon, serviceDTOSet);
		
		
		return ResponseEntity.ok(booking);
		
		
		
	}
	
	@GetMapping("/customer")
	public ResponseEntity<Set<BookingDTO>>getBookingByCustomer(
			
		
			){
		
		
		
		List<Booking>bookings=bookingService.getBookingByCustomer(
				1L);
		
		return ResponseEntity.ok(getBookingDTOs(bookings));
		
	}
	
	@GetMapping("/salon")
	public ResponseEntity<Set<BookingDTO>>getBookingBySalon(
	
){	
		List<Booking>bookings=bookingService.getBookingBySalon(
				1L);
		
		return ResponseEntity.ok(getBookingDTOs(bookings));
		
	}
	 private Set<BookingDTO> getBookingDTOs(List<Booking> bookings){
		 return bookings.stream()
				 .map(booking ->{
					 return BookingMapper.toDTO(booking);
					 
				 }).collect(Collectors.toSet());
	 }
		
		@GetMapping("/{bookingId}")
		public ResponseEntity<BookingDTO>getBookingById(
		@PathVariable Long bookingId) throws Exception{	
			Booking booking=bookingService.getBookingById(bookingId);
			
			
			return ResponseEntity.ok(BookingMapper.toDTO(booking));
			
			
		}	
		@GetMapping("/{bookingId}/status")
		public ResponseEntity<BookingDTO>updateBookingStatus(
		@PathVariable Long bookingId
		,@RequestParam BookingStatus status) throws Exception{	
			
			Booking booking=bookingService.updateBooking(bookingId, status);
			
			
			
			return ResponseEntity.ok(BookingMapper.toDTO(booking));
			
			
		}
		
		@GetMapping("/slots/salon/{salonId}/date{date}")
		public ResponseEntity<List<BookingSlotDTO>>getBookedSlot(
		@PathVariable Long salonId,
		@RequestParam(required = false) LocalDate date) throws Exception{	
			
			List<Booking> bookings=bookingService.getBookingsByDate(date, salonId);
			
			List<BookingSlotDTO> slotDTOs=bookings.stream()
					.map(booking ->{
						BookingSlotDTO slotDTO=new BookingSlotDTO();
						slotDTO.setStartTime(booking.getStartTime());
						slotDTO.setEndTime(booking.getEndTime());
						return slotDTO;
						
					}).collect(Collectors.toList());
			
			
			return ResponseEntity.ok(slotDTOs);
			
			
		}
		@GetMapping("/report")
		public ResponseEntity<SalonReport>getSalonReport(
		) throws Exception{	
			
			SalonReport report=bookingService.getSalonReport(1L);
				
			
			
			return ResponseEntity.ok(report);
			
			
		}
}

