
 package com.examly.springapp.dto;

public class LoginDTO {
    private String usernameOrEmail;
    private String password;
    private String role; // added for frontend convenience (optional)

    public LoginDTO() {}

    public LoginDTO(String usernameOrEmail, String password, String role) {
        this.usernameOrEmail = usernameOrEmail;
        this.password = password;
        this.role = role;
    }

    public String getUsernameOrEmail() { return usernameOrEmail; }
    public void setUsernameOrEmail(String usernameOrEmail) { this.usernameOrEmail = usernameOrEmail; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
