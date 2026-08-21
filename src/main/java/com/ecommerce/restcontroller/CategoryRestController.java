package com.ecommerce.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.config.AppConstants;
import com.ecommerce.payload.CategoryDTO;
import com.ecommerce.payload.CategoryResponse;
import com.ecommerce.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class CategoryRestController {

	@Autowired
	private CategoryService categoryService;

	@PostMapping("/public/categories")
	public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO categoryDTO) {

		CategoryDTO savedcategory = categoryService.createCategory(categoryDTO);

		return new ResponseEntity<>(savedcategory, HttpStatus.CREATED);

	}

	@GetMapping("/public/categories")
	public ResponseEntity<CategoryResponse> getAllCategory(
			@RequestParam(name = "pageNumber",defaultValue=AppConstants.PAGE_NUMBER , required=false) Integer pageNumber,
			@RequestParam(name = "pageSize",defaultValue=AppConstants.PAGE_SIZE , required=false) Integer pageSize,
			@RequestParam(name="sortBy",defaultValue=AppConstants.SORT_CATEGORIES_BY, required=false) String sortBy, 
			@RequestParam(name="sortOrder",defaultValue=AppConstants.SORT_DIR , required=false) String sortOrder) {

		CategoryResponse categoryResponse = categoryService.getAllCategory(pageNumber, pageSize,sortBy,sortOrder);

		return new ResponseEntity<>(categoryResponse, HttpStatus.OK);
	   }

	@DeleteMapping("/admin/categories/{categoryId}")
	public ResponseEntity<CategoryDTO> deleteCategoryB(@PathVariable Long categoryId) {
		CategoryDTO deletedCategory = categoryService.deleteCategory(categoryId);
		return new ResponseEntity<>(deletedCategory, HttpStatus.OK);
	}

	@PutMapping("/update/{categoryId}")
	public ResponseEntity<CategoryDTO> updateCategory(@Valid @RequestBody CategoryDTO categoryDTO,
			@PathVariable Long categoryId) {
		CategoryDTO updatedCategoryDTO = categoryService.updateCategory(categoryDTO, categoryId);

		return new ResponseEntity<>(updatedCategoryDTO, HttpStatus.OK);
	}

}
