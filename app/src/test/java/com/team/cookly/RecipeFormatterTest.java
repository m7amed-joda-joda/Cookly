package com.team.cookly;

import static org.junit.Assert.*;

import com.team.cookly.utils.RecipeFormatter;

import org.junit.Test;

import java.util.List;

public class RecipeFormatterTest {

    @Test
    public void splitLines_splitsEachLine() {
        List<String> result = RecipeFormatter.splitLines("2 eggs\n1 cup flour");
        assertEquals(2, result.size());
        assertEquals("2 eggs", result.get(0));
        assertEquals("1 cup flour", result.get(1));
    }

    @Test
    public void splitLines_ignoresEmptyLinesAndSpaces() {
        List<String> result = RecipeFormatter.splitLines("  salt  \n\n   \npepper");
        assertEquals(2, result.size());
        assertEquals("salt", result.get(0));
        assertEquals("pepper", result.get(1));
    }

    @Test
    public void splitLines_handlesWindowsLineEnding() {
        List<String> result = RecipeFormatter.splitLines("salt\r\npepper");
        assertEquals("salt", result.get(0));
        assertEquals("pepper", result.get(1));
    }

    @Test
    public void splitLines_nullText_returnsEmptyList() {
        assertTrue(RecipeFormatter.splitLines(null).isEmpty());
    }

    @Test
    public void formatIngredients_addsBulletToEachItem() {
        assertEquals("• 2 eggs\n• 1 cup flour",
                RecipeFormatter.formatIngredients("2 eggs\n1 cup flour"));
    }

    @Test
    public void formatIngredients_emptyText_returnsEmptyString() {
        assertEquals("", RecipeFormatter.formatIngredients(""));
        assertEquals("", RecipeFormatter.formatIngredients(null));
    }

    @Test
    public void formatSteps_numbersEachStep() {
        assertEquals("1. Mix\n\n2. Bake",
                RecipeFormatter.formatSteps("Mix\nBake"));
    }

    @Test
    public void formatSteps_emptyLinesDoNotBreakNumbering() {
        assertEquals("1. Mix\n\n2. Bake",
                RecipeFormatter.formatSteps("Mix\n\n   \nBake"));
    }

    @Test
    public void formatSteps_emptyText_returnsEmptyString() {
        assertEquals("", RecipeFormatter.formatSteps(null));
    }
}