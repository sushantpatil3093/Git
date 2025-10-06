package com.zosh.service;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zosh.CategoryRepository;
import com.zosh.model.Category;
import com.zosh.payload.dto.SalonDTO;

@Service
public class CategoryServiceImpl implements CategoryService {

	@Autowired
	CategoryRepository categoryRepo;
	
	
	@Override
	public Category saveCategory(Category category, SalonDTO salonDTO) {
		// TODO Auto-generated method stub
	
		Category newCatgeory= new Category();
		newCatgeory.setName(category.getImage());
		newCatgeory.setSalonId(salonDTO.getId());
		newCatgeory.setImage(category.getImage());
		
		
		return categoryRepo.save(newCatgeory);
	}

	@Override
	public Set<Category>getAllCategororiesById(Long id) {
		// TODO Auto-generated method stub
		return categoryRepo.findBysalonId(id);
	}

	@Override
	public Category getCatgoriesById(Long id) throws Exception {
		// TODO Auto-generated method stub
		Category category=categoryRepo.findById(id).orElse(null);
		
		if(category==null) {
			throw new Exception("category not exist with id"+id);
		}
		
		return category;
	}

	@Override
	public void deleteCategoryById(Long id,Long salonId) throws Exception {
		// TODO Auto-generated method stub
		
	Category category=getCatgoriesById(id);
	if(!category.getSalonId().equals(salonId)) {
		throw new Exception("dont have persomission to delete");
	}
	categoryRepo.deleteById(id);
	
	
	}

}
