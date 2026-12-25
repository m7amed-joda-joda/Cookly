package com.team.cookly.utils;


public class HomeState {

    public static boolean showEmptyMessage(boolean isLoading, int count) {
        return !isLoading && count == 0;
    }

    public static boolean showList(boolean isLoading, int count) {
        return !isLoading && count > 0;
    }
}