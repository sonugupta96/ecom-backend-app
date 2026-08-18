package com.ecommerce.service;

import java.util.List;

import com.ecommerce.entity.Category;
import com.ecommerce.exception.ResourceNotFoundException;

public interface CategoryService {

	public String saveCategory(Category category);
	public List<Category> getAllCategory();
	public String deleteCategoryById(Long categoryId);
	public String updateCategory(Category category ,Long categoryId);
	
}
