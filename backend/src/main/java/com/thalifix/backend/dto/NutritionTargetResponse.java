package com.thalifix.backend.dto;

// DTO: the exact shape the API returns.
public record NutritionTargetResponse(
        double bmr,
        int dailyCalorieTarget,
        int proteinTargetGrams) {
}
