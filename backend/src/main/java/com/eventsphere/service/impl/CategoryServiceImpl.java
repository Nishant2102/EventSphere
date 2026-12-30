package com.eventsphere.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventsphere.dto.CategoryResponse;
import com.eventsphere.entity.Category;
import com.eventsphere.exception.ResourceNotFoundException;
import com.eventsphere.mapper.CategoryMapper;
import com.eventsphere.repository.CategoryRepository;
import com.eventsphere.service.CategoryService;


@Service
@Transactional(readOnly=true)
public class CategoryServiceImpl implements CategoryService{
	
	private final CategoryRepository categoryRepository;

	public CategoryServiceImpl(
	        CategoryRepository categoryRepository) {

	    this.categoryRepository = categoryRepository;
	}
	
	@Override
	public List<CategoryResponse> getAllCategories() {
		
		return categoryRepository
				.findByActiveTrueOrderByNameAsc()
				.stream()
				.map(CategoryMapper::toResponse)
				.toList();
	}

	@Override
	public CategoryResponse getCategoryById(Long id) {
		Category category = categoryRepository
				.findByIdAndActiveTrue(id)
				.orElseThrow(()->
					new ResourceNotFoundException("Category not found with id: " + id)
				);
		return CategoryMapper.toResponse(category);
	}
	
}
