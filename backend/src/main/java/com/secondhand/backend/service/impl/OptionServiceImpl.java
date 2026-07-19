package com.secondhand.backend.service.impl;

import com.secondhand.backend.dto.response.CategoryOptionResponse;
import com.secondhand.backend.dto.response.CityOptionResponse;
import com.secondhand.backend.dto.response.ConditionOptionResponse;
import com.secondhand.backend.entity.Category;
import com.secondhand.backend.entity.City;
import com.secondhand.backend.enums.ProductCondition;
import com.secondhand.backend.repository.CategoryRepository;
import com.secondhand.backend.repository.CityRepository;
import com.secondhand.backend.service.OptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OptionServiceImpl implements OptionService {

    private final CityRepository cityRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public List<CityOptionResponse> getAllCities() {
        return cityRepository.findAll()
                .stream()
                .map(city -> new CityOptionResponse(city.getId(), city.getName()))
                .toList();
    }

    @Override
    public List<CategoryOptionResponse> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(category -> new CategoryOptionResponse(category.getId(), category.getName()))
                .toList();
    }

    @Override
    public List<ConditionOptionResponse> getAllConditions() {
        return Arrays.stream(ProductCondition.values())
                .map(condition -> new ConditionOptionResponse(
                        condition.name(),
                        formatLabel(condition.name())
                ))
                .toList();
    }

    private String formatLabel(String enumName) {
        return Arrays.stream(enumName.toLowerCase().split("_"))
                .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                .reduce((a, b) -> a + " " + b)
                .orElse(enumName);
    }
}
