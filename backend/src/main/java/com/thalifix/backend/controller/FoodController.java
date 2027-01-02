package com.thalifix.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thalifix.backend.entity.FoodItem;
import com.thalifix.backend.service.FoodService;

// Controller layer: only request/response. Day 4 moved the repository
// behind FoodService, so the flow is Controller -> Service -> Repository.
@RestController
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping("/api/foods")
    public List<FoodItem> foods() {
        return foodService.getAllFoods();
    }
}
