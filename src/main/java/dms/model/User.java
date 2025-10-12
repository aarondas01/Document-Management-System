package dms.model;

import java.util.UUID;

public class User {
    private final String userId;
    private final String username;
    private final String role; // e.g., "ADMIN", "EDITOR", "VIEWER"

    public User(String username, String role) {
        this.userId = UUID.randomUUID().toString();
        this.username = username;
        this.role = role;
    }

    // Getters
    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
}