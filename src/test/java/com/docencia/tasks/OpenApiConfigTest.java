package com.docencia.tasks;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import io.swagger.v3.oas.models.OpenAPI;

public class OpenApiConfigTest {

    @Test
    void testOpenAPIConfigBuilt() {
        OpenApiConfig openApiConfig = new OpenApiConfig();

        OpenAPI openAPI = openApiConfig.openAPI();
        Assertions.assertNotNull(openAPI);
        Assertions.assertTrue(openAPI.getClass().equals(OpenAPI.class));
    }
}
