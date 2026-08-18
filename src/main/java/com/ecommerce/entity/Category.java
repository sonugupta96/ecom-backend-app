package com.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="category_tab")
public class Category {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long categoryId;
	
	//@NotBlank
	@Size(min=5,message="contain only 5 char")
	private String categoryName;
    

	public Long getCategoryId() {
		return categoryId;
	}

    public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

    public String getCategoryName() {
		return categoryName;
	}

    public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

    @Override
	public String toString() {
		return "Category [categoryId=" + categoryId + ", categoryName=" + categoryName + "]";
	}

}
