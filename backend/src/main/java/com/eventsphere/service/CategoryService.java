package com.eventsphere.service;

import java.util.List;

import com.eventsphere.dto.CategoryResponse;

public interface CategoryService {

    List<CategoryResponse> getAllCategories();

    CategoryResponse getCategoryById(Long id);
}