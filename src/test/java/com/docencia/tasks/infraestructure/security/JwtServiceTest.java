package com.docencia.tasks.infraestructure.security;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class JwtServiceTest {

    private final static String secret = "${APP_JWT_SECRET:CAMBIA_ESTE_SECRETO_MUY_LARGO_ES_PARA_HACER_TESTS}";
    private final static String username = "jesus1234";
    private final static JwtService jwtService = new JwtService(secret, 60);

    @Test
    void testGenerateToken() {
        String token = jwtService.generateToken(username);
        Assertions.assertNotNull(token);
        Assertions.assertTrue(token.length() > 12);
    }

    @Test
    void testIsValidWithGoodToken() {
        String token = jwtService.generateToken(username);
        Assertions.assertTrue(jwtService.isValid(token));
    }

    @Test
    void testIsValidWithBadToken() {
        Assertions.assertFalse(jwtService.isValid("HolaSoyUnToken"));
    }

    @Test
    void testExtractUsername() {
        String token = jwtService.generateToken(username);
        String extractedUsername = jwtService.extractUsername(token);
        Assertions.assertEquals(username, extractedUsername);
    }

}
