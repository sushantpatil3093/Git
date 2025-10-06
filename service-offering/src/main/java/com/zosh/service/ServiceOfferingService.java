package com.zosh.service;

import java.util.List;
import java.util.Set;

import com.zosh.model.ServiceOffering;
import com.zosh.payload.dto.CategoryDTO;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.payload.dto.ServiceDTO;

public interface ServiceOfferingService {

	ServiceOffering createService(SalonDTO saloDto,
			                  ServiceDTO serviceDTO,
			                   CategoryDTO categoryDTO);
	

 ServiceOffering updateService(Long serviceId,ServiceOffering service) throws Exception;
 
 Set<ServiceOffering>getAllServiceBySalonId(Long salonId,Long categoryId);
 
 Set<ServiceOffering>getServicesById(Set<Long> ids);
 ServiceOffering getServicebyId(Long id) throws Exception;
 
}
