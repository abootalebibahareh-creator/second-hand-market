package com.secondhand.backend.service;

import com.secondhand.backend.dto.request.AddCategoryRequest;
import com.secondhand.backend.dto.response.CategoryResponse;

import java.util.List;

public interface CategoryService {

    public List<CategoryResponse> getAllCategories();

    public CategoryResponse addCategory(AddCategoryRequest request);
}

