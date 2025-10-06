package com.zosh.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zosh.model.Salon;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.payload.dto.UserDTO;
import com.zosh.repository.SalonRepository;


@Service
public class SalonServiceImpl implements SalonService {

	@Autowired
	private SalonRepository salonRepository;
	
	@Override
	public Salon createSalon(SalonDTO req, UserDTO user) {
		// TODO Auto-generated method stub
	Salon salon=new Salon();
	
	salon.setName(req.getName());
	salon.setAddress(req.getAddress());
	salon.setEmail(req.getEmail());
	salon.setCity(req.getCity());
	salon.setImages(req.getImages());
	salon.setOwnerId(user.getId());
	salon.setOpenTime(req.getOpenTime());
	salon.setCloseTime(req.getCloseTime());
	salon.setPhoneNumber(req.getPhoneNumber());
	
	return salonRepository.save(salon);
	
		
	}

	@Override
	public Salon updateSalon(SalonDTO salon, UserDTO user, Long salonId) throws Exception {
		// TODO Auto-generated method stub
		
		Salon existingSalon=salonRepository.findById(salonId).orElse(null);
		if(!salon.getOwnerId().equals(user.getId())) {
			throw new Exception("you dont have permission to update this salon");
		}
		
		if(existingSalon !=null) {
			
			existingSalon.setCity(salon.getCity());
			existingSalon.setName(salon.getName());
			existingSalon.setAddress(salon.getAddress());
			existingSalon.setEmail(salon.getEmail());
			existingSalon.setImages(salon.getImages());
			existingSalon.setOpenTime(salon.getOpenTime());
			existingSalon.setCloseTime(salon.getCloseTime());
			existingSalon.setOwnerId(user.getId());
			existingSalon.setPhoneNumber(salon.getPhoneNumber());
		 return salonRepository.save(existingSalon);
		}
		
		throw new Exception("salon not exist");
	}

	@Override
	public List<Salon> getAllSalons() {
		// TODO Auto-generated method stub
		
		
		return salonRepository.findAll();
	}

	@Override
	public Salon getSalonById(Long salonId) throws Exception {
		// TODO Auto-generated method stub
	Salon	salon =salonRepository.findById(salonId).orElse(null);
	
	if(salon==null) {
		throw new Exception("salon not exist");
	}
	return salon;
	}

	@Override
	public Salon getSalonByWonerId(Long ownerId) {
		// TODO Auto-generated method stub
		return salonRepository.findByOwnerId(ownerId);
		
	}

	@Override
	public List<Salon> searchSalonByCity(String city) {
		// TODO Auto-generated method stub
		return salonRepository.searchSalons(city);
	}

}
