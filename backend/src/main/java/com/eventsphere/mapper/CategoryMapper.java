package com.eventsphere.mapper;

import com.eventsphere.dto.CategoryResponse;
import com.eventsphere.entity.Category;

public final class CategoryMapper {
	private CategoryMapper() {
		
	}
	public static CategoryResponse toResponse(Category category) {
		return new CategoryResponse(category.getId(), category.getName(), category.getDescription());
	}
}
