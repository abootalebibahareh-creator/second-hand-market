package com.secondhand.backend.controller;

import com.secondhand.backend.dto.response.CategoryOptionResponse;
import com.secondhand.backend.dto.response.CityOptionResponse;
import com.secondhand.backend.dto.response.ConditionOptionResponse;
import com.secondhand.backend.service.OptionService;
import com.secondhand.backend.enums.ProductCondition;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/options")
@RequiredArgsConstructor
public class OptionController {

    private final OptionService optionService;

    @GetMapping("/cities")
    public List<CityOptionResponse> getCities() {
        return optionService.getAllCities();
    }

    @GetMapping("/categories")
    public List<CategoryOptionResponse> getCategories() {
        return optionService.getAllCategories();
    }

    /*@GetMapping("/conditions")
    public List<ConditionOptionResponse> getConditions() {
        return optionService.getAllConditions();
    }*/

    @GetMapping("/conditions")
    public ResponseEntity<List<String>> getProductConditions() {
        List<String> conditions = Arrays.stream(ProductCondition.values())
                .map(Enum::name)
                .toList();
        return ResponseEntity.ok(conditions);
    }

}
