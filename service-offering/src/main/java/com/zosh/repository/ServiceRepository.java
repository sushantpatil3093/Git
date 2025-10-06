package com.zosh.repository;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

import com.zosh.model.ServiceOffering;

@Repository
public interface ServiceRepository extends JpaRepository<ServiceOffering, Long>
{

	Set<ServiceOffering>findBySalonId(Long salonId);
	
	
	
}
