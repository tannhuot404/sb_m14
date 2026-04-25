package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Category;
import com.example.demo.serviceImp.CategoryService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("api/category")
public class CategoryController {
	@Autowired
	private CategoryService service;

	@GetMapping
	public ResponseEntity<List<Category>> getAllCategory() {
		return ResponseEntity.ok(service.getAll());
	}
	// localhost/api/cagory/1
	@GetMapping("/{id}")
	public ResponseEntity<Category> getMethodName(@PathVariable Long id) {
		Optional<Category> category = service.getById(id);
		if (category.isPresent()) {
			return ResponseEntity.ok(category.get());
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Category());
	}
	
	@PostMapping
	public ResponseEntity<String> getById(@RequestBody Category entity) {
		service.create(entity);
		return ResponseEntity.status(HttpStatus.CREATED).body("Category created");
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<String> update(@PathVariable Long id, @RequestBody Category entity) {
		Boolean isSucess = service.update(id, entity);
		if (isSucess) {
			return ResponseEntity.status(HttpStatus.OK).body("Updated");
		}
		
		return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found");
	}
}
