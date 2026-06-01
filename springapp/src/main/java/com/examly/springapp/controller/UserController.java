
// package com.examly.springapp.controller;

// import com.examly.springapp.dto.RegisterDTO;
// import com.examly.springapp.dto.UserDTO;
// import com.examly.springapp.service.UserService;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;
// import java.util.Optional;

// @RestController
// @RequestMapping("/users")
// @CrossOrigin(origins = "*")
// public class UserController {

//     @Autowired
//     private UserService userService;

//     // Get all users
//     //  @PreAuthorize("hasRole('ROLE_ADMIN')")
//     @GetMapping("/fetch")
//     public ResponseEntity<List<UserDTO>> getAllUsers() {
//         return ResponseEntity.ok(userService.getAllUsers());
//     }

//     // Register new user
//     @PostMapping("/register")
//     public ResponseEntity<UserDTO> registerUser(@RequestBody RegisterDTO dto) {
//         return ResponseEntity.ok(userService.registerUser(dto));
//     }

//     // Update user by ID
//     @PutMapping("/update/{id}")
//     public ResponseEntity<UserDTO> updateUser(@PathVariable Long id, @RequestBody RegisterDTO dto) {
//         return ResponseEntity.ok(userService.updateUser(id, dto));
//     }

//     // Delete user
//     @DeleteMapping("/delete/{id}")
//     public ResponseEntity<String> deleteUser(@PathVariable Long id) {
//         userService.deleteUser(id);
//         return ResponseEntity.ok("User deleted successfully!");
//     }

//     // Get user by ID
//     @GetMapping("/{id}")
//     public ResponseEntity<Optional<UserDTO>> getUserById(@PathVariable Long id) {
//         return ResponseEntity.ok(userService.getUserById(id));
//     }
// }
package com.examly.springapp.controller;

import com.examly.springapp.dto.RegisterDTO;
import com.examly.springapp.dto.UserDTO;
import com.examly.springapp.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired 
private UserRepo userRepo;
    // Get all users
    @GetMapping("/fetch")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // Register new user
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterDTO dto) {
        try {
            UserDTO created = userService.registerUser(dto);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Update user
    @PutMapping("/update/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id, @RequestBody RegisterDTO dto) {
        return ResponseEntity.ok(userService.updateUser(id, dto));
    }

    // Delete user
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully!");
    }
    // For internal use when you need the entity
public User getUserEntityById(Long id) {
    return userRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
}

    // Get user by ID
    // @GetMapping("/{id}")
    // public ResponseEntity<Optional<UserDTO>> getUserById(@PathVariable Long id) {
    //     return ResponseEntity.ok(userService.getUserById(id));
    // }
}