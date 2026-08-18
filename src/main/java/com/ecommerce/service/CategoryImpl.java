package com.ecommerce.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.Category;
import com.ecommerce.exception.APIException;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.repository.CategoryRepository;

@Service
public class CategoryImpl implements CategoryService {

	
	@Autowired
	private CategoryRepository categoryRepo;
	
	@Override
	public String saveCategory(Category category) {
		Category saveCategory=categoryRepo.findByCategoryName(category.getCategoryName());
		if(saveCategory!=null) { 
			throw new APIException("Category with the name "
			        + category.getCategoryName()
			        + " already exists");
		}
	    Category saveC = categoryRepo.save(category);
		return "Category is saved "+saveC.getCategoryId();
	}

	@Override
	public List<Category> getAllCategory() {
		
		List<Category> categories = categoryRepo.findAll() ;
		if(categories.isEmpty())
			throw new APIException("No Category created till now");
		return categories;
		
	}

	@Override
	public String deleteCategoryById(Long categoryId){
		Optional<Category> category = categoryRepo.findById(categoryId);
		if(category.isPresent()) {
			categoryRepo.delete(category.get());
		}else {
			
	        throw new ResourceNotFoundException("Category","categoryId",categoryId);
	        
		}
        return "Category deleted successfully with id:" + categoryId;	
        
}

	@Override
	public String updateCategory(Category category, Long categoryId) {
		Category existingCategory = categoryRepo.findById(categoryId)
				.orElseThrow(()-> new ResourceNotFoundException("Category","categoryId",categoryId));
		existingCategory.setCategoryName(category.getCategoryName());
		Category updatedCategory = categoryRepo.save(existingCategory);
		
		
		return "category is update"+updatedCategory.getCategoryId();
	}
	
	  
	
	
    
	
}
