package bg.softuni.petcare.user;

import bg.softuni.petcare.model.enums.UserRole;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.UUID;

@Component
@SessionScope
public class CurrentUser {

    private UUID id;

    private String username;

    private UserRole role;

    public boolean isLoggedIn() {
        return id != null;
    }

    public boolean isAdmin() {
        return role == UserRole.ADMIN;
    }

    public void clear() {
        this.id = null;
        this.username = null;
        this.role = null;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}