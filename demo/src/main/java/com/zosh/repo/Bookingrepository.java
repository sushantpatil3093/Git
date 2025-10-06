package com.zosh.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zosh.model.Booking;

public interface Bookingrepository extends JpaRepository<Booking, Long>{

	List<Booking>findByCustomerId(Long customerId);
	List<Booking>findBysalonId(Long salonId);
}
