package com.ecommerce.restcontroller;

import java.util.List;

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
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.entity.Category;
import com.ecommerce.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/Categories")
public class CategoryRestController {

	@Autowired
	private CategoryService categoryService;
	
	@PostMapping("/saves")
	public ResponseEntity<String> addCategory(@Valid @RequestBody Category category){
		
		String saveCategory = categoryService.saveCategory(category);
		
		return new ResponseEntity<String>(saveCategory,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/saves")
	public ResponseEntity<List<Category>> fetchAllCategory(){
		
		List<Category> list = categoryService.getAllCategory();	
		return new ResponseEntity<>(list,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{categoryId}")
	public ResponseEntity<String> deleteCategoryById(@PathVariable Long categoryId){
	String msg = categoryService.deleteCategoryById(categoryId); 
		
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
	
	
	@PutMapping("/update/{categoryId}")
	public ResponseEntity<String> updateCategory(@Valid @RequestBody Category category ,@PathVariable Long categoryId){
	String msg = categoryService.updateCategory(category, categoryId);
		
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
	
	
	
	
	
}
