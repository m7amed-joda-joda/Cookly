package com.team.cookly.utils;

public class OwnershipChecker {

    //check if the current user owen the recipe
    public static boolean isOwner(String currentUserId, String creatorId) {
        if (currentUserId == null || currentUserId.isEmpty()) {
            return false;
        }
        return currentUserId.equals(creatorId);
    }
}