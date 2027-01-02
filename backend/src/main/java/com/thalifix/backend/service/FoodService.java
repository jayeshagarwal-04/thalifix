package com.thalifix.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.thalifix.backend.entity.FoodItem;
import com.thalifix.backend.repository.FoodItemRepository;

// Service layer between controller and repository.
// Today it only forwards the call; budget ranking rules will live here later.
@Service
public class FoodService {

    private final FoodItemRepository foodItemRepository;

    public FoodService(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    public List<FoodItem> getAllFoods() {
        return foodItemRepository.findAll();
    }
}
