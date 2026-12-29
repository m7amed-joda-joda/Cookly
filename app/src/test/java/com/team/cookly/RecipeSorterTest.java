package com.team.cookly;

import static org.junit.Assert.*;

import com.team.cookly.model.Recipe;
import com.team.cookly.utils.RecipeSorter;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class RecipeSorterTest {

    private Recipe makeRecipe(String title, long time) {
        Recipe recipe = new Recipe();
        recipe.setTitle(title);
        recipe.setTimestamp(time);
        return recipe;
    }

    @Test
    public void sortNewestFirst_putsNewestFirst() {
        List<Recipe> list = new ArrayList<>();
        list.add(makeRecipe("old", 100));
        list.add(makeRecipe("new", 300));
        list.add(makeRecipe("middle", 200));

        RecipeSorter.sortNewestFirst(list);

        assertEquals("new", list.get(0).getTitle());
        assertEquals("middle", list.get(1).getTitle());
        assertEquals("old", list.get(2).getTitle());
    }

    @Test
    public void sortNewestFirst_recipeWithoutTime_goesLast() {
        List<Recipe> list = new ArrayList<>();
        list.add(makeRecipe("noTime", 0));
        list.add(makeRecipe("withTime", 500));

        RecipeSorter.sortNewestFirst(list);

        assertEquals("withTime", list.get(0).getTitle());
    }

    @Test
    public void sortNewestFirst_emptyList_doesNotFail() {
        List<Recipe> list = new ArrayList<>();
        RecipeSorter.sortNewestFirst(list);
        assertTrue(list.isEmpty());
    }

    @Test
    public void sortNewestFirst_nullList_doesNotFail() {
        RecipeSorter.sortNewestFirst(null);
    }
}