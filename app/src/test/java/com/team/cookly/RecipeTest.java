package com.team.cookly;

import static org.junit.Assert.*;
import org.junit.Test;
import com.team.cookly.model.Recipe;

public class RecipeTest {

    @Test
    public void hasImage_withUrl_returnsTrue() {
        Recipe recipe = new Recipe();
        recipe.setRecipeImageUrl("https://example.com/a.jpg");
        assertTrue(recipe.hasImage());
    }

    @Test
    public void hasImage_withEmptyUrl_returnsFalse() {
        Recipe recipe = new Recipe();
        recipe.setRecipeImageUrl("");
        assertFalse(recipe.hasImage());
    }

    @Test
    public void hasImage_withNullUrl_returnsFalse() {
        assertFalse(new Recipe().hasImage());
    }

    @Test
    public void setTitle_savesTitle() {
        Recipe recipe = new Recipe();
        recipe.setTitle("Pasta");
        assertEquals("Pasta", recipe.getTitle());
    }
}