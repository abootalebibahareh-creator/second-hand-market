package com.secondhand.backend.service;

import com.secondhand.backend.dto.response.CategoryOptionResponse;
import com.secondhand.backend.dto.response.CityOptionResponse;
import com.secondhand.backend.dto.response.ConditionOptionResponse;

import java.util.List;

public interface OptionService {
    List<CityOptionResponse> getAllCities();
    List<CategoryOptionResponse> getAllCategories();
    List<ConditionOptionResponse> getAllConditions();
}
