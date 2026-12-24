package com.team.cookly.utils;

import com.team.cookly.model.Recipe;

import java.util.Collections;
import java.util.List;

public class RecipeSorter {

    // لإظهار العناصر الأحدث أولاً
    public static void sortNewestFirst(List<Recipe> recipes) {
        if (recipes == null) {
            return;
        }
        Collections.sort(recipes, (first, second) ->
            Long.compare(second.getTimestamp(), first.getTimestamp()));
    }
}