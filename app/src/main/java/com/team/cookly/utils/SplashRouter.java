package com.team.cookly.utils;

public class SplashRouter {

    public enum Destination { HOME, LOGIN }

    public static Destination decide(boolean isSignedIn) {
        return isSignedIn ? Destination.HOME : Destination.LOGIN;
    }
}