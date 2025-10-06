package com.zosh.controller;

import java.util.Set;

import org.apache.catalina.connector.Response;
import org.aspectj.lang.annotation.RequiredTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zosh.model.Category;
import com.zosh.service.CategoryService;

@RestController
@RequestMapping("/api/categories")

public class CategoryController {

	@Autowired
	private CategoryService categoryService;
	
	@GetMapping("/salon/{id}")
	public ResponseEntity<Set<Category>>getCategoriesBySalon(@PathVariable Long id) throws Exception{
		
		Set<Category>categories=categoryService.getAllCategororiesById(id);
		return ResponseEntity.ok(categories);
	}
	
	
	@GetMapping("/id")
	public ResponseEntity<Set<Category>>getCategoriesById(@PathVariable Long id) throws Exception{
		
		Set<Category>categories=categoryService.getAllCategororiesById(id);
		return ResponseEntity.ok(categories);
	}
}
