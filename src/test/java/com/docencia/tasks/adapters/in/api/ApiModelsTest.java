package com.docencia.tasks.adapters.in.api;

import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ApiModelsTest {

    @Test
    void testLoginRequest() {
        LoginRequest loginRequest = new LoginRequest();
        String userTest = "user";
        String passTest = "1234";
        loginRequest.setUsername(userTest);
        loginRequest.setPassword(passTest);
        Assertions.assertEquals(userTest, loginRequest.getUsername());
        Assertions.assertEquals(passTest, loginRequest.getPassword());
    }

    @Test
    void testTaskRequest() {
        TaskRequest taskRequest = new TaskRequest();
        String title = "Title";
        String description = "Description";
        Boolean completed = true;
        taskRequest.setTitle(title);
        taskRequest.setDescription(description);
        taskRequest.setCompleted(completed);
        Assertions.assertEquals(title, taskRequest.getTitle());
        Assertions.assertEquals(description, taskRequest.getDescription());
        Assertions.assertEquals(completed, taskRequest.getCompleted());
    }

    @Test
    void testTaskResponse() {
        TaskResponse taskResponse = new TaskResponse();
        Long id = 1L;
        String title = "Title";
        String description = "Description";
        boolean completed = false;
        taskResponse.setId(id);
        taskResponse.setDescription(description);
        taskResponse.setTitle(title);
        taskResponse.setCompleted(completed);
        Assertions.assertEquals(id, taskResponse.getId());
        Assertions.assertEquals(title, taskResponse.getTitle());
        Assertions.assertEquals(description, taskResponse.getDescription());
        Assertions.assertEquals(completed, taskResponse.isCompleted());
    }

    @Test
    void testTokenResponse() {
        TokenResponse tokenResponse = new TokenResponse();
        String token = UUID.randomUUID().toString();
        tokenResponse.setToken(token);
        Assertions.assertEquals(token, tokenResponse.getToken());
        TokenResponse newTokenResponse = new TokenResponse(token);
        Assertions.assertEquals(tokenResponse.getToken(), newTokenResponse.getToken());
    }

}
