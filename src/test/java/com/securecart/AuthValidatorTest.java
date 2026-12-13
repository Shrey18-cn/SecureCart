package com.securecart;

import org.junit.Test;
import static org.junit.Assert.*;

public class AuthValidatorTest {

    @Test
    public void validCredentialsShouldPass() {
        assertTrue(AuthValidator.isValid(
            "admin", "Secure123", "admin", "Secure123"));
    }

    @Test
    public void wrongPasswordShouldFail() {
        assertFalse(AuthValidator.isValid(
            "admin", "wrong", "admin", "Secure123"));
    }

    @Test
    public void wrongUsernameShouldFail() {
        assertFalse(AuthValidator.isValid(
            "user", "Secure123", "admin", "Secure123"));
    }

    @Test
    public void nullCredentialsShouldFail() {
        assertFalse(AuthValidator.isValid(
            null, null, "admin", "Secure123"));
    }
}
