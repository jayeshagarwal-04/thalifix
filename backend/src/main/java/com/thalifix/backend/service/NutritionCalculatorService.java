package com.thalifix.backend.service;

import org.springframework.stereotype.Service;

import com.thalifix.backend.dto.NutritionTargetRequest;
import com.thalifix.backend.dto.NutritionTargetResponse;
import com.thalifix.backend.exception.InvalidInputException;
import com.thalifix.backend.model.Gender;

// Service layer: all calculation and rules live here, not in the controller.
// Numbers are calculated deterministically in Java - never by an LLM.
@Service
public class NutritionCalculatorService {

    private static final int LOSE_ADJUSTMENT_KCAL = -500;
    private static final int GAIN_ADJUSTMENT_KCAL = 300;
    private static final int MINIMUM_DAILY_KCAL = 1200;

    public NutritionTargetResponse calculate(NutritionTargetRequest request) {
        validate(request);

        double bmr = calculateBmr(request);
        double tdee = bmr * request.activityLevel().getFactor();

        int calorieTarget = (int) Math.round(tdee) + calorieAdjustment(request);
        calorieTarget = Math.max(calorieTarget, MINIMUM_DAILY_KCAL);

        int proteinTarget = (int) Math.round(request.weightKg() * proteinPerKg(request));

        return new NutritionTargetResponse(
                Math.round(bmr * 100.0) / 100.0,
                calorieTarget,
                proteinTarget);
    }

    // Mifflin-St Jeor equation.
    private double calculateBmr(NutritionTargetRequest request) {
        double base = 10 * request.weightKg()
                + 6.25 * request.heightCm()
                - 5 * request.age();
        return request.gender() == Gender.MALE ? base + 5 : base - 161;
    }

    private int calorieAdjustment(NutritionTargetRequest request) {
        return switch (request.goal()) {
            case LOSE -> LOSE_ADJUSTMENT_KCAL;
            case MAINTAIN -> 0;
            case GAIN -> GAIN_ADJUSTMENT_KCAL;
        };
    }

    private double proteinPerKg(NutritionTargetRequest request) {
        return switch (request.goal()) {
            case LOSE, GAIN -> 2.0;
            case MAINTAIN -> 1.6;
        };
    }

    private void validate(NutritionTargetRequest request) {
        if (request == null) {
            throw new InvalidInputException("Request body is required");
        }
        if (request.heightCm() <= 0) {
            throw new InvalidInputException("heightCm must be greater than 0");
        }
        if (request.weightKg() <= 0) {
            throw new InvalidInputException("weightKg must be greater than 0");
        }
        if (request.age() <= 0) {
            throw new InvalidInputException("age must be greater than 0");
        }
        if (request.gender() == null) {
            throw new InvalidInputException("gender is required: MALE or FEMALE");
        }
        if (request.activityLevel() == null) {
            throw new InvalidInputException("activityLevel is required: SEDENTARY, LIGHT, MODERATE or ACTIVE");
        }
        if (request.goal() == null) {
            throw new InvalidInputException("goal is required: LOSE, MAINTAIN or GAIN");
        }
    }
}
