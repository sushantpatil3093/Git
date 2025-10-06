package com.zosh.controller;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zosh.model.Category;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.service.CategoryService;
@RestController
@RequestMapping("/api/categories/salon-owner")
public class SalonCategoryController {

	@Autowired
	private CategoryService categoryService;


@PostMapping	
public ResponseEntity<Category>createCategory(@RequestBody Category category) throws Exception{
	
	SalonDTO salonDTO=new SalonDTO();
	salonDTO.setId(1L);
	
	Category savedCategory=categoryService.saveCategory(category, salonDTO);
	return ResponseEntity.ok(savedCategory);
	
}


@DeleteMapping("/{id}")
public ResponseEntity<String>deleteCategory(@PathVariable Long id) throws Exception{
	
	SalonDTO salonDTO=new SalonDTO();
	salonDTO.setId(1L);
	
categoryService.deleteCategoryById(id, salonDTO.getId());
	
	return ResponseEntity.ok("category delete successfully");
	
}
 
}
