package com.team.cookly;

import static org.junit.Assert.*;

import com.team.cookly.utils.ImageUrlHelper;

import org.junit.Test;

public class ImageUrlHelperTest {

    @Test
    public void nullUrl_returnsEmpty() {
        assertEquals("", ImageUrlHelper.getCardImageUrl(null));
    }

    @Test
    public void cloudinaryUrl_getsResizeOptions() {
        String url = "https://res.cloudinary.com/demo/image/upload/abc.jpg";
        String result = ImageUrlHelper.getCardImageUrl(url);
        assertEquals("https://res.cloudinary.com/demo/image/upload/f_auto,q_auto,w_500,c_fill/abc.jpg", result);
    }

    @Test
    public void otherUrl_staysTheSame() {
        String url = "https://example.com/a.jpg";
        assertEquals(url, ImageUrlHelper.getCardImageUrl(url));
    }
}