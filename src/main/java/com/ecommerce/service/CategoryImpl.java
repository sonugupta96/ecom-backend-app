package com.ecommerce.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.Category;
import com.ecommerce.exception.APIException;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.payload.CategoryDTO;
import com.ecommerce.payload.CategoryResponse;
import com.ecommerce.repository.CategoryRepository;

@Service
public class CategoryImpl implements CategoryService {

	@Autowired
	private CategoryRepository categoryRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public CategoryDTO createCategory(CategoryDTO categoryDTO) {
		Category category = modelMapper.map(categoryDTO, Category.class);

		Category categoryfromDb = categoryRepo.findByCategoryName(category.getCategoryName());
		if (categoryfromDb != null) {
			throw new APIException("Category with the name " + categoryDTO.getCategoryName() + " already exists");
		}
		Category savedCategory = categoryRepo.save(category);
		return modelMapper.map(savedCategory, CategoryDTO.class);

	}

	@Override
	public CategoryResponse getAllCategory(Integer pageNumber,Integer pageSize,String sortBy,String sortOrder) {
        
		Sort sortByOrder=sortOrder.equalsIgnoreCase("asc")? 
				Sort.by(sortBy).ascending()
				:Sort.by(sortBy).descending();
		
		
		Pageable pageDetails=PageRequest.of(pageNumber, pageSize,sortByOrder);
		Page<Category> categoryPage=categoryRepo.findAll(pageDetails);
		
		List<Category> categories = categoryPage.getContent();
		if (categories.isEmpty())
			throw new APIException("No Category created till now");
		List<CategoryDTO> categoryDTO = categories.stream()
				.map(category -> modelMapper.map(category, CategoryDTO.class)).toList();

		CategoryResponse categoryResponse = new CategoryResponse();
		categoryResponse.setContent(categoryDTO);
		categoryResponse.setPageNumber(categoryPage.getNumber());
		categoryResponse.setPageSize(categoryPage.getSize());
		categoryResponse.setToatalElements(categoryPage.getTotalElements());
		categoryResponse.setTotalPages(categoryPage.getTotalPages());
		categoryResponse.setLastPage(categoryPage.isLast());

		return categoryResponse;

	}

	@Override
	public CategoryDTO deleteCategory(Long categoryId) {
		Category category = categoryRepo.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));
		categoryRepo.delete(category);
		return modelMapper.map(category, CategoryDTO.class);
	}

	@Override
	public CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId) {
		Category existingCategory = categoryRepo.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));
		existingCategory.setCategoryName(categoryDTO.getCategoryName());
		Category updatedCategory = categoryRepo.save(existingCategory);
		return modelMapper.map(updatedCategory, CategoryDTO.class);
	}

}
