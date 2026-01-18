package com.docencia.tasks.adapters.in.controller;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import com.docencia.tasks.adapters.in.api.LoginRequest;
import com.docencia.tasks.adapters.in.api.TokenResponse;
import com.docencia.tasks.business.AuthService;
import com.docencia.tasks.infraestructure.security.JwtService;

public class AuthControllerTest {

    private static AuthController authController;
    private static AuthService authServiceMock;
    private static JwtService jwtServiceMock;

    @BeforeAll
    static void beforeAll() {
        authServiceMock = mock(AuthService.class);
        jwtServiceMock = mock(JwtService.class);
        authController = new AuthController(authServiceMock, jwtServiceMock);
    }

    @BeforeEach
    void beforeEach() {
        when(authServiceMock.validateCredentials("jesus", "1234")).thenReturn(true);
    }

    @Test
    void testLoginGoesCorrectly() {
        LoginRequest goodRequest = new LoginRequest("jesus", "1234");
        TokenResponse response = authController.login(goodRequest);
        Assertions.assertNotNull(response);
    }

    @Test
    void testLoginGoesBad() {
        LoginRequest badRequest = new LoginRequest("hacker", "4321");
        Assertions.assertThrows(ResponseStatusException.class, () -> authController.login(badRequest));
    }
}
