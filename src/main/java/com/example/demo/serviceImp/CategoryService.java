package com.example.demo.serviceImp;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Category;
import com.example.demo.repository.ICategoryRepository;
import com.example.demo.service.ICategoryService;

@Service
public class CategoryService implements ICategoryService {

	@Autowired
	private ICategoryRepository repo;
	
	@Override
	public List<Category> getAll() {
		return repo.findAll();
	}

	@Override
	public Optional<Category> getById(Long id) {
		return repo.findById(id);
	}

	@Override
	public Category create(Category item) {
		Category newCate = new Category();
		newCate.setName(item.getName());
		return repo.save(newCate);
	}

	@Override
	public Boolean update(Long id, Category item) {
		Optional<Category> existedItem = repo.findById(id);
		if (existedItem.isPresent()) {
			existedItem.get().setName(item.getName());
			repo.save(existedItem.get());
			return true;
		}
		return false;
	}

	@Override
	public Boolean delete(Long id) {
		Optional<Category> existedItem = repo.findById(id);
		if (existedItem.isPresent()) {
			repo.deleteById(id);
			return true;
		}
		return false;
	}

}
