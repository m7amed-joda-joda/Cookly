package com.team.cookly;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class SplashRouterTest {
    @Test
    public void signedInUser_goesHome() {
        assertEquals(SplashRouter.Destination.HOME, SplashRouter.decide(true));
    }

    @Test
    public void guest_goesToLogin() {
        assertEquals(SplashRouter.Destination.LOGIN, SplashRouter.decide(false));
    }
}