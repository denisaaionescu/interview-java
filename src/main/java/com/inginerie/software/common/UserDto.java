package com.inginerie.software.common;

public class UserDto {
    public Long id;
    public String username;
    public String email;
    public boolean isActive;
    public String roleName;

    public UserDto(Long id, String username, String email, boolean isActive, String roleName) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.isActive = isActive;
        this.roleName = roleName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}
