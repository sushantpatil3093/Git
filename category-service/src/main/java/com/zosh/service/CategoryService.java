package com.zosh.service;

import java.util.List;
import java.util.Set;

import com.zosh.model.Category;
import com.zosh.payload.dto.SalonDTO;

public interface CategoryService {

	Category saveCategory(Category category,SalonDTO salonDTO)throws Exception;
	
	Set<Category>getAllCategororiesById(Long id)throws Exception;
	
	Category getCatgoriesById(Long id)throws Exception;
	void deleteCategoryById(Long id,Long salonId) throws Exception;
	
	
	
	
}
