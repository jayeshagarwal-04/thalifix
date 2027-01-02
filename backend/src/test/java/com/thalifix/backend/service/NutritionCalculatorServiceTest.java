package com.thalifix.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.thalifix.backend.dto.NutritionTargetRequest;
import com.thalifix.backend.dto.NutritionTargetResponse;
import com.thalifix.backend.exception.InvalidInputException;
import com.thalifix.backend.model.ActivityLevel;
import com.thalifix.backend.model.Gender;
import com.thalifix.backend.model.Goal;

class NutritionCalculatorServiceTest {

    private final NutritionCalculatorService service = new NutritionCalculatorService();

    @Test
    void maleModerateLoseMatchesWorkedExample() {
        NutritionTargetResponse result = service.calculate(new NutritionTargetRequest(
                175, 70, 22, Gender.MALE, ActivityLevel.MODERATE, Goal.LOSE));

        assertEquals(1688.75, result.bmr());
        assertEquals(2118, result.dailyCalorieTarget());
        assertEquals(140, result.proteinTargetGrams());
    }

    @Test
    void femaleModerateMaintainMatchesWorkedExample() {
        NutritionTargetResponse result = service.calculate(new NutritionTargetRequest(
                160, 55, 22, Gender.FEMALE, ActivityLevel.MODERATE, Goal.MAINTAIN));

        assertEquals(1279.0, result.bmr());
        assertEquals(1982, result.dailyCalorieTarget());
        assertEquals(88, result.proteinTargetGrams());
    }

    @Test
    void invalidAgeIsRejected() {
        assertThrows(InvalidInputException.class, () -> service.calculate(
                new NutritionTargetRequest(175, 70, 0, Gender.MALE, ActivityLevel.MODERATE, Goal.LOSE)));
    }
}
