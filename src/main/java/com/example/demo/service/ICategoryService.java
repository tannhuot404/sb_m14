package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.entity.Category;

public interface ICategoryService {
	public List<Category> getAll();
	public Optional<Category> getById(Long id);
	public Category create(Category item);
	public Boolean update(Long id, Category item);
	public Boolean delete(Long id);
}
