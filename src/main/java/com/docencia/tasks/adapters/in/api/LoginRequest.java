package com.docencia.tasks.adapters.in.api;

/**
 * Class LoginRequest.
 * Represents a login request with username and password.
 * 
 * @author JesusLugo2002
 */
public class LoginRequest {

    private String username;
    private String password;

    /**
     * Empty constructor.
     */
    public LoginRequest() {
    }

    /**
     * Constructor with all fields.
     * 
     * @param username - Username.
     * @param password - Password.
     */
    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
