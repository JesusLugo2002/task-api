package com.docencia.tasks.business;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AuthServiceTest {

    private static AuthService authService = new AuthService();

    @Test
    void testValidateGoodCredentials() {
        Assertions.assertTrue(authService.validateCredentials("user", "pass"));
    }

    @Test
    void testValidateBadCredentials() {
        Assertions.assertFalse(authService.validateCredentials("imHacker", "pass"));
        Assertions.assertFalse(authService.validateCredentials("user", "1234"));
        Assertions.assertFalse(authService.validateCredentials("imHacker", "1234"));
    }
}
