package com.team.cookly;

import static org.junit.Assert.*;
import org.junit.Test;

public class VideoLinkValidatorTest {

    @Test
    public void emptyLink_isValid() {
        assertTrue(VideoLinkValidator.isValidVideoLink(""));
        assertTrue(VideoLinkValidator.isValidVideoLink("   "));
    }

    @Test
    public void nullLink_isValid() {
        assertTrue(VideoLinkValidator.isValidVideoLink(null));
    }

    @Test
    public void youtubeLink_isValid() {
        assertTrue(VideoLinkValidator.isValidVideoLink("https://www.youtube.com/watch?v=abc123"));
    }

    @Test
    public void shortYoutubeLink_isValid() {
        assertTrue(VideoLinkValidator.isValidVideoLink("https://youtu.be/abc123"));
    }

    @Test
    public void mobileYoutubeLink_isValid() {
        assertTrue(VideoLinkValidator.isValidVideoLink("https://m.youtube.com/watch?v=abc123"));
    }

    @Test
    public void otherWebsite_isInvalid() {
        assertFalse(VideoLinkValidator.isValidVideoLink("https://example.com/video"));
    }

    @Test
    public void textWithoutLink_isInvalid() {
        assertFalse(VideoLinkValidator.isValidVideoLink("my video"));
    }
}