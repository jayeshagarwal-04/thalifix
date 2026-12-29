package com.thalifix.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thalifix.backend.model.Food;

@RestController
public class FoodController {

    // Day 2: static list to fix the API shape first.
    // Day 3 will serve the same endpoint from the database (JPA + MySQL seed data).
    @GetMapping("/api/foods")
    public List<Food> foods() {
        return List.of(
                new Food("Soya chunks", 345, 52.0, 33.0, 0.5, 13.0),
                new Food("Egg", 155, 13.0, 1.1, 11.0, 0.0),
                new Food("Milk (toned)", 60, 3.2, 4.8, 3.0, 0.0),
                new Food("Arhar dal", 343, 22.0, 57.0, 1.5, 15.0),
                new Food("Rice", 360, 6.7, 80.0, 0.6, 1.3),
                new Food("Atta", 340, 12.0, 72.0, 1.7, 11.0),
                new Food("Oats", 389, 16.9, 66.0, 6.9, 10.6),
                new Food("Banana", 89, 1.1, 23.0, 0.3, 2.6),
                new Food("Dahi", 60, 3.5, 4.7, 3.3, 0.0),
                new Food("Roasted chana", 360, 19.0, 58.0, 5.0, 12.0),
                new Food("Peanuts", 567, 26.0, 16.0, 49.0, 8.5));
    }
}
