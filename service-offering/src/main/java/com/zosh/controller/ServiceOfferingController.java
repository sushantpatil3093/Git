package com.zosh.controller;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zosh.model.ServiceOffering;
import com.zosh.service.ServiceOfferingService;


@RestController
@RequestMapping("/api/service-offering")
public class ServiceOfferingController {

	@Autowired
	private ServiceOfferingService serviceOfferingService;
	
	@GetMapping("/salon/{salonId}")
	public ResponseEntity<Set<ServiceOffering>>getServiceBySalonId(
			@PathVariable Long salonId,
		@RequestParam(required = false)Long categoryId){
		
		Set<ServiceOffering>serviceOffering=serviceOfferingService.getAllServiceBySalonId(salonId, categoryId);
		return ResponseEntity.ok(serviceOffering);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ServiceOffering>getServiceById(
			@PathVariable Long id)throws Exception{
		
		ServiceOffering serviceOffering=serviceOfferingService.getServicebyId(id);
		
		return ResponseEntity.ok(serviceOffering);
	}
	@GetMapping("/list/{ids}")
	public ResponseEntity<Set<ServiceOffering>>getServiceByIds(
			@PathVariable Set<Long> ids){
		
		Set<ServiceOffering>serviceOffering=serviceOfferingService.getServicesById(ids);
		
		return ResponseEntity.ok(serviceOffering);
	}
}
