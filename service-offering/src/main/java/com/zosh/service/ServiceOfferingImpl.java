package com.zosh.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zosh.model.ServiceOffering;
import com.zosh.payload.dto.CategoryDTO;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.payload.dto.ServiceDTO;
import com.zosh.repository.ServiceRepository;

@Service
public class ServiceOfferingImpl implements ServiceOfferingService {

	@Autowired
	private ServiceRepository serviceRepository;
	
	
	@Override
	public ServiceOffering createService(SalonDTO saloDto, ServiceDTO serviceDTO, CategoryDTO categoryDTO) {
		// TODO Auto-generated method stub
		
		ServiceOffering serviceOffering=new ServiceOffering();
		serviceOffering.setImage(serviceDTO.getImage());
		serviceOffering.setSalonId(saloDto.getId());
		serviceOffering.setName(serviceDTO.getName());
		serviceOffering.setDescription(serviceDTO.getDescription());
		serviceOffering.setCategoryId(categoryDTO.getId());
		serviceOffering.setPrice(serviceDTO.getPrice());
		serviceOffering.setDuration(serviceDTO.getDuration());
		
		
		System.out.println(categoryDTO.getId());
		return serviceRepository.save(serviceOffering);
		
	}

	@Override
	public ServiceOffering updateService(Long serviceId, ServiceOffering service) throws Exception {
		// TODO Auto-generated method stub
		
		ServiceOffering serviceOffering=serviceRepository.findById(serviceId).orElse(null);
		if(serviceOffering==null) {
			throw new Exception("service not exist with id"+serviceId);
		
		}
		
		//ServiceOffering serviceOffering=new ServiceOffering();
		serviceOffering.setImage(service.getImage());

		serviceOffering.setName(service.getName());
		serviceOffering.setDescription(service.getDescription());

		serviceOffering.setPrice(service.getPrice());
		serviceOffering.setDuration(service.getDuration());
		
		return serviceRepository.save(serviceOffering);
	}

	@Override
	public Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId) {
		// TODO Auto-generated method stub
		Set<ServiceOffering>services= serviceRepository.findBySalonId(salonId);
	 
		if(categoryId!=null) {
			services=services.stream().filter((service)->service.getCategoryId()!=null && 
					service.getCategoryId()==categoryId).collect(Collectors.toSet());
		
		}
		return services;
	
	}

	@Override
	public Set<ServiceOffering> getServicesById(Set<Long> ids) {
		// TODO Auto-generated method stub
		List<ServiceOffering> services=serviceRepository.findAllById(ids);
		return new HashSet<>(services);
	
	
	
	}

	@Override
	public ServiceOffering getServicebyId(Long id) throws Exception {
	
		
		ServiceOffering serviceOffering=serviceRepository.findById(id).orElse(null);
		if(serviceOffering==null) {
			throw new Exception("service not exist with id"+id);
		
		}
		return serviceOffering;
	}

}
