package com.docencia.tasks.adapters.in.api;

/**
 * Class TokenResponse.
 * Represents a task response with the token string.
 * 
 * @author JesusLugo2002.
 */
public class TokenResponse {

    private String token;

    /**
     * Empty constructor.
     */
    public TokenResponse() {
    }

    /**
     * Constructor with token field.
     * 
     * @param token - User token.
     */
    public TokenResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

}
