package com.zosh.service;

import java.util.List;

import com.zosh.model.Salon;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.payload.dto.UserDTO;

public interface SalonService {

	
	Salon createSalon(SalonDTO req,UserDTO user);
	
	Salon updateSalon(SalonDTO salon,UserDTO user,Long salonId) throws Exception;
	
	List<Salon>getAllSalons();
	
	Salon getSalonById(Long salonId) throws Exception;
	
	Salon getSalonByWonerId(Long ownerId);
	
	List<Salon>searchSalonByCity(String city);
	
	
}
