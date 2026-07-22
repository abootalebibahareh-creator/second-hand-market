package com.secondhand.backend.service.impl;

import com.secondhand.backend.dto.request.AddCategoryRequest;
import com.secondhand.backend.dto.response.CategoryResponse;
import com.secondhand.backend.entity.Category;
import com.secondhand.backend.exception.DuplicateCategoryException;
import com.secondhand.backend.repository.CategoryRepository;
import com.secondhand.backend.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository ;

    //constructor
    public CategoryServiceImpl (CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<CategoryResponse> getAllCategories() {

        List<Category> categories = categoryRepository.findAll();

        List<CategoryResponse> categoryResponses = new ArrayList<>();

        for (Category category :categories){
            CategoryResponse categoryResponse = new CategoryResponse(category.getId() , category.getName());
            categoryResponses.add(categoryResponse);
        }

        return categoryResponses;

    }

    @Override
    public CategoryResponse addCategory(AddCategoryRequest request) {

        if (categoryRepository.existsByName(request.getName())) {
            throw new DuplicateCategoryException("Category already exists");
        }

        Category category = new Category();
        category.setName(request.getName());

        Category savedCategory = categoryRepository.save(category);

        return new CategoryResponse(savedCategory.getId(), savedCategory.getName());
    }
}
