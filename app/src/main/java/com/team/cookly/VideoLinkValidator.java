package com.team.cookly;

public class VideoLinkValidator {

    public static boolean isValidVideoLink(String url) {
        if (url == null || url.trim().isEmpty()) {
            return true;
        }
        String link = url.trim().toLowerCase();
        return link.startsWith("https://www.youtube.com/")
                || link.startsWith("https://youtube.com/")
                || link.startsWith("https://m.youtube.com/")
                || link.startsWith("https://youtu.be/");
    }
}