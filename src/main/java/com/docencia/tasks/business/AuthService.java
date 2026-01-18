package com.docencia.tasks.business;

import org.springframework.stereotype.Service;

/**
 * Class AuthService.
 * Service that validates user credentials.
 * 
 * @author JesusLugo2002.
 */
@Service
public class AuthService {

  private static final String CURRENT_USERNAME = "user";
  private static final String CURRENT_PASSWORD = "pass";

  /**
   * Validates credentials checking if username and password are equals
   * to the current target credentials.
   * 
   * @param username - Username.
   * @param password - User password.
   * @return True if are valid, false otherwise.
   */
  public boolean validateCredentials(String username, String password) {
    return CURRENT_USERNAME.equals(username) && CURRENT_PASSWORD.equals(password);
  }
}