package com.team.cookly.utils;

import java.util.ArrayList;
import java.util.List;

public class RecipeFormatter {

    public static List<String> splitLines(String text) {
        List<String> items = new ArrayList<>();
        if (text == null) {
            return items;
        }
        for (String line : text.split("\n")) {
            String item = line.trim();
            if (!item.isEmpty()) {
                items.add(item);
            }
        }
        return items;
    }

    //تقسيم المكونات في نقاط
    public static String formatIngredients(String text) {
        StringBuilder result = new StringBuilder();
        for (String item : splitLines(text)) {
            result.append("• ").append(item).append("\n");
        }
        return result.toString().trim();
    }

    //ترقيم الخطوات
    public static String formatSteps(String text) {
        StringBuilder result = new StringBuilder();
        int number = 1;
        for (String step : splitLines(text)) {
            result.append(number).append(". ").append(step).append("\n\n");
            number++;
        }
        return result.toString().trim();
    }
}