package Creational.Singleton;



import Shared.Logger.Logger;
import java.util.HashMap;
import java.util.Map;
 // Imports the Singleton

public class LoginSystem {
    private Map<String, String> users = new HashMap<>();
    // Access the Singleton instance
    private Logger logger = Logger.getInstance(); 

    public LoginSystem() {
        users.put("Ajay", "1234");
        users.put("Arun", "5678");
        logger.info("LoginSystem initialized with sample users");
    }

    public void login(String username, String password) {
        // Defensive Programming and Validation
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            System.out.println("Login failed: Credentials cannot be empty.");
            logger.warn("Failed login attempt with empty credentials.");
            return;
        }

        if (users.containsKey(username) && users.get(username).equals(password)) {
            System.out.println("Login successful for user: " + username);
            logger.info("User " + username + " logged in successfully.");
        } else {
            System.out.println("Login failed for user: " + username);
            logger.warn("Failed login attempt for user: " + username);
        }
    }
}