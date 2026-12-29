package com.thalifix.backend.model;

// Nutrition values are per 100g (dry weight for dal/rice/atta/oats/soya).
public record Food(String name, int calories, double protein, double carbs, double fats, double fiber) {
}
