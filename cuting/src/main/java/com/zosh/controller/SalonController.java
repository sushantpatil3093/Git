package com.zosh.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zosh.mapper.SalonMapper;
import com.zosh.model.Salon;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.payload.dto.UserDTO;
import com.zosh.service.SalonService;


import java.util.List;

@RestController
@RequestMapping("/api/salons")
public class SalonController {

	@Autowired
	private SalonService salonService;
	
	//http://localhost9091/api/salons
	
	@PostMapping
	public ResponseEntity<SalonDTO> createsalon(@RequestBody SalonDTO salonDTO){
		UserDTO userDTO=new UserDTO();
		userDTO.setId(1L);
		
		
		Salon salon=salonService.createSalon(salonDTO, userDTO);
		SalonDTO salonDTO1=SalonMapper.mapToDTO(salon);
		return ResponseEntity.ok(salonDTO1);
	}
	@PutMapping("/{id}")
	public ResponseEntity<SalonDTO> updatesalon(@PathVariable("id") Long salonId,  @RequestBody SalonDTO salonDTO) throws Exception{
		UserDTO userDTO=new UserDTO();
		userDTO.setId(1L);
		
		
		Salon salon=salonService.updateSalon(salonDTO, userDTO, salonId);
		SalonDTO salonDTO1=SalonMapper.mapToDTO(salon);
		return ResponseEntity.ok(salonDTO1);
	}
	
	@GetMapping()
	public ResponseEntity<List<SalonDTO>>getSalons() throws Exception{
		
		List<Salon>salons=salonService.getAllSalons();
		
		List<SalonDTO>salonDTOS=salons.stream().map((salon)->
		{
			SalonDTO salonDTO=SalonMapper.mapToDTO(salon);
			return salonDTO;
		}
		).toList();
		return ResponseEntity.ok(salonDTOS);
	}
	
	
	@GetMapping("/{salonId}")
	public ResponseEntity<SalonDTO> getsalonById(@PathVariable Long salonId) throws Exception{
		
		Salon salon=salonService.getSalonById(salonId);
		
		SalonDTO salonDTO=SalonMapper.mapToDTO(salon);
		
		return ResponseEntity.ok(salonDTO);
	}

	@GetMapping("/search")
	public ResponseEntity<List<SalonDTO>>searchSalons(@RequestParam ("city")String city) throws Exception{
		
		List<Salon>salons=salonService.searchSalonByCity(city);
		
		List<SalonDTO>salonDTOS=salons.stream().map((salon)->
		{
			SalonDTO salonDTO=SalonMapper.mapToDTO(salon);
			return salonDTO;
		}
		).toList();
		return ResponseEntity.ok(salonDTOS);
	}
	@GetMapping("/owner")
	public ResponseEntity<SalonDTO> getsalonByOwnerId(
			@PathVariable Long salonId
			) throws Exception{
		UserDTO userDTO=new UserDTO();
		userDTO.setId(1L);
		
		Salon salon=salonService.getSalonByWonerId(userDTO.getId());
		
		
		SalonDTO salonDTO=SalonMapper.mapToDTO(salon);
		
		return ResponseEntity.ok(salonDTO);
	}
	
}
