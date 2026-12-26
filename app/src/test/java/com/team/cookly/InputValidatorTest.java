package com.team.cookly;
import static org.junit.Assert.*;

import com.team.cookly.utils.InputValidator;

import org.junit.Test;
public class InputValidatorTest {
    @Test public void validName() { assertTrue(InputValidator.isValidName("Ali")); }
    @Test public void emptyName() { assertFalse(InputValidator.isValidName("  ")); }
    @Test public void validEmail() { assertTrue(InputValidator.isValidEmail("a@b.com")); }
    @Test public void invalidEmail() { assertFalse(InputValidator.isValidEmail("abc")); }
    @Test public void nullEmail() { assertFalse(InputValidator.isValidEmail(null)); }
    @Test public void shortPassword() { assertFalse(InputValidator.isValidPassword("1234567")); }
    @Test public void validPassword() { assertTrue(InputValidator.isValidPassword("12345678")); }
    @Test public void notEmptyText() { assertTrue(InputValidator.isNotEmpty("abc")); }
    @Test public void emptyText() { assertFalse(InputValidator.isNotEmpty("   ")); }
}
