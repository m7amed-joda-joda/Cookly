package com.team.cookly.utils;


public class ImageUrlHelper {

    public static String getCardImageUrl(String url) {
        if (url == null || url.isEmpty()) {
            return "";
        }
        if (!url.contains("/upload/")) {
            return url;
        }
        return url.replace("/upload/", "/upload/f_auto,q_auto,w_500,c_fill/");
    }
}