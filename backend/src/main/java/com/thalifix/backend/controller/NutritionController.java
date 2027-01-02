package com.thalifix.backend.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.thalifix.backend.dto.NutritionTargetRequest;
import com.thalifix.backend.dto.NutritionTargetResponse;
import com.thalifix.backend.service.NutritionCalculatorService;

// Controller layer: take the request, hand it to the service, return the response.
// No calculation happens here.
@RestController
public class NutritionController {

    private final NutritionCalculatorService nutritionCalculatorService;

    public NutritionController(NutritionCalculatorService nutritionCalculatorService) {
        this.nutritionCalculatorService = nutritionCalculatorService;
    }

    @PostMapping("/api/nutrition/targets")
    public NutritionTargetResponse calculateTargets(@RequestBody NutritionTargetRequest request) {
        return nutritionCalculatorService.calculate(request);
    }
}
