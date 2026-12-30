package com.team.cookly;

import com.team.cookly.utils.InputValidator;
public class RecipeValidator {

    public static boolean isValidTitle(String title) {
        if (!InputValidator.isNotEmpty(title)) {
            return false;
        }
        int length = title.trim().length();
        return length >= 3 && length <= 60;
    }

    public static boolean isValidCategory(String category) {
        return InputValidator.isNotEmpty(category);
    }

    public static boolean isValidIngredients(String ingredients) {
        return InputValidator.isNotEmpty(ingredients);
    }

    public static boolean isValidSteps(String steps) {
        return InputValidator.isNotEmpty(steps);
    }
}