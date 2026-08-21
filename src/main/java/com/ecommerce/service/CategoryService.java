package com.ecommerce.service;

import com.ecommerce.payload.CategoryDTO;
import com.ecommerce.payload.CategoryResponse;

public interface CategoryService {

	public CategoryDTO createCategory(CategoryDTO categoryDTO);
	public CategoryResponse getAllCategory(Integer pageNumber,Integer pageSize,String sortBy,String sortOrder);
	public CategoryDTO deleteCategory(Long categoryId);
	public CategoryDTO updateCategory(CategoryDTO categoryDTO ,Long categoryId);
	
}
