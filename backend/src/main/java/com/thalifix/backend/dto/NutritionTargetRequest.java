package com.thalifix.backend.dto;

import com.thalifix.backend.model.ActivityLevel;
import com.thalifix.backend.model.Gender;
import com.thalifix.backend.model.Goal;

// DTO: the exact shape the API accepts. The entity/database shape stays separate.
public record NutritionTargetRequest(
        double heightCm,
        double weightKg,
        int age,
        Gender gender,
        ActivityLevel activityLevel,
        Goal goal) {
}
