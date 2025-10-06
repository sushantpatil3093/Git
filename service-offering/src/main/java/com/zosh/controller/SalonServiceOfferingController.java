package com.zosh.controller;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zosh.model.ServiceOffering;
import com.zosh.payload.dto.CategoryDTO;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.payload.dto.ServiceDTO;
import com.zosh.service.ServiceOfferingService;

@RestController
@RequestMapping("/api/service-offering/salon-owner")
public class SalonServiceOfferingController {

	@Autowired
	private ServiceOfferingService serviceOfferingService;
	
	@PostMapping
	public ResponseEntity<ServiceOffering>createService(
	
			@RequestBody ServiceDTO serviceDTO){
		System.out.println("Received ServiceDTO category: " + serviceDTO.getCategory());
		      SalonDTO salonDTO=new SalonDTO();
		      salonDTO.setId(1L);
		      

		      CategoryDTO categoryDTO=new CategoryDTO();
		      categoryDTO.setId(serviceDTO.getCategory());
		      System.out.println("CategoryDTO id: " + categoryDTO.getId());
		      ServiceOffering serviceOfferings=serviceOfferingService
		    		  .createService(salonDTO, serviceDTO,categoryDTO);
		      
		      
		      return ResponseEntity.ok(serviceOfferings);
	}
	
	@PostMapping("/{id}")
	public ResponseEntity<ServiceOffering>updateService(
	     @PathVariable Long id,
	     @RequestBody ServiceOffering serviceOffering) throws Exception{

		   
		      ServiceOffering serviceOfferings=serviceOfferingService.updateService(id,serviceOffering);
		      
		      return ResponseEntity.ok(serviceOfferings);
	}
	
}
