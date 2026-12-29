package com.team.cookly;

import static org.junit.Assert.*;

import com.team.cookly.utils.HomeState;

import org.junit.Test;

public class HomeStateTest {

    @Test
    public void loading_showsNeitherEmptyNorList() {
        assertFalse(HomeState.showEmptyMessage(true, 0));
        assertFalse(HomeState.showList(true, 0));
    }

    @Test
    public void loadedWithNoRecipes_showsEmptyMessage() {
        assertTrue(HomeState.showEmptyMessage(false, 0));
        assertFalse(HomeState.showList(false, 0));
    }

    @Test
    public void loadedWithRecipes_showsList() {
        assertTrue(HomeState.showList(false, 3));
        assertFalse(HomeState.showEmptyMessage(false, 3));
    }
}