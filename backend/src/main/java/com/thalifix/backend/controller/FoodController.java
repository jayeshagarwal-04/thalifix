package com.thalifix.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thalifix.backend.entity.FoodItem;
import com.thalifix.backend.repository.FoodItemRepository;

@RestController
public class FoodController {

    private final FoodItemRepository foodItemRepository;

    // Constructor injection: the controller asks for the repository,
    // Spring's container creates it and hands it over (Day 2's DI, in real use).
    public FoodController(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    // Day 3: same endpoint, now served from MySQL instead of a static list.
    @GetMapping("/api/foods")
    public List<FoodItem> foods() {
        return foodItemRepository.findAll();
    }
}
