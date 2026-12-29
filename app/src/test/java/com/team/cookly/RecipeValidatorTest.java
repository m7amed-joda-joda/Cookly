package com.team.cookly;

import static org.junit.Assert.*;
import org.junit.Test;

public class RecipeValidatorTest {

    private String makeText(int length) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append("a");
        }
        return text.toString();
    }

    @Test
    public void validTitle_returnsTrue() {
        assertTrue(RecipeValidator.isValidTitle("Pasta"));
    }

    @Test
    public void titleTooShort_returnsFalse() {
        assertFalse(RecipeValidator.isValidTitle("ab"));
    }

    @Test
    public void titleTooLong_returnsFalse() {
        assertFalse(RecipeValidator.isValidTitle(makeText(61)));
    }

    @Test
    public void titleWithMaxLength_returnsTrue() {
        assertTrue(RecipeValidator.isValidTitle(makeText(60)));
    }

    @Test
    public void emptyOrNullTitle_returnsFalse() {
        assertFalse(RecipeValidator.isValidTitle("   "));
        assertFalse(RecipeValidator.isValidTitle(null));
    }

    @Test
    public void emptyCategory_returnsFalse() {
        assertFalse(RecipeValidator.isValidCategory(""));
    }

    @Test
    public void validCategory_returnsTrue() {
        assertTrue(RecipeValidator.isValidCategory("Desserts"));
    }

    @Test
    public void ingredients_emptyIsInvalid_textIsValid() {
        assertFalse(RecipeValidator.isValidIngredients("  \n  "));
        assertTrue(RecipeValidator.isValidIngredients("2 eggs\n1 cup flour"));
    }

    @Test
    public void steps_emptyIsInvalid_textIsValid() {
        assertFalse(RecipeValidator.isValidSteps(null));
        assertTrue(RecipeValidator.isValidSteps("Mix everything\nBake for 20 minutes"));
    }
}