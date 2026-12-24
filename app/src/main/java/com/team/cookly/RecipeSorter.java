package com.team.cookly;

import com.team.cookly.Model.Recipe;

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