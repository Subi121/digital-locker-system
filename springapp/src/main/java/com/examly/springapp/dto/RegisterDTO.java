
// package com.examly.springapp.dto;

// public class RegisterDTO {
//     private String username;
//     private String email;
//     private String password;
//     private String role; // added

//     public RegisterDTO() {}

//     public RegisterDTO(String username, String email, String password, String role) {
//         this.username = username;
//         this.email = email;
//         this.password = password;
//         this.role = role;
//     }

//     // Getters & Setters
//     public String getUsername() { return username; }
//     public void setUsername(String username) { this.username = username; }

//     public String getEmail() { return email; }
//     public void setEmail(String email) { this.email = email; }

//     public String getPassword() { return password; }
//     public void setPassword(String password) { this.password = password; }

//     public String getRole() { return role; }
//     public void setRole(String role) { this.role = role; }
// }
package com.examly.springapp.dto;

public class RegisterDTO {
    private String username;
    private String email;
    private String password;
    private String role; // optional

    public RegisterDTO() {}

    public RegisterDTO(String username, String email, String password, String role) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Getters & Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}