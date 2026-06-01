
// package com.examly.springapp.service;

// import com.examly.springapp.dto.RegisterDTO;
// import com.examly.springapp.dto.UserDTO;
// import com.examly.springapp.model.Role;
// import com.examly.springapp.model.User;
// import com.examly.springapp.repository.UserRepo;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.List;
// import java.util.Optional;
// import java.util.stream.Collectors;

// @Service
// public class UserService {

//     @Autowired 
//     private UserRepo userRepo;

//     // Convert Entity -> DTO
//     private UserDTO mapToDTO(User user) {
//         return new UserDTO(
//                 user.getId(),
//                 user.getUsername(),
//                 user.getEmail(),
//                 user.getRole().name()
//         );
//     }

//     // Get all users as DTO
//     public List<UserDTO> getAllUsers() {
//         return userRepo.findAll()
//                 .stream()
//                 .map(this::mapToDTO)
//                 .collect(Collectors.toList());
//     }

//     // Register new user
//     public UserDTO registerUser(RegisterDTO dto) {
//         User user = new User(
//                 dto.getUsername(),
//                 dto.getEmail(),
//                 dto.getPassword(),
//                 Role.ROLE_USER   // default role
//         );
//         User saved = userRepo.save(user);
//         return mapToDTO(saved);
//     }

//     // Update user by ID
//     public UserDTO updateUser(Long id, RegisterDTO dto) {
//         User user = userRepo.findById(id).orElseThrow();
//         user.setUsername(dto.getUsername());
//         user.setEmail(dto.getEmail());
//         user.setPassword(dto.getPassword());
//         User updated = userRepo.save(user);
//         return mapToDTO(updated);
//     }

//     // Delete user
//     public void deleteUser(Long id) {
//         userRepo.deleteById(id);
//     }

//     // Get single user
//     public Optional<UserDTO> getUserById(Long id) {
//         return userRepo.findById(id).map(this::mapToDTO);
//     }
//     public User getUserEntityById(Long id) {
//     return userRepo.findById(id)
//             .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
// }

// }
package com.examly.springapp.service;

import com.examly.springapp.dto.RegisterDTO;
import com.examly.springapp.dto.UserDTO;
import com.examly.springapp.model.Role;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired 
    private UserRepo userRepo;

    // Convert Entity -> DTO
    private UserDTO mapToDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole().name()
        );
    }

    // Get all users
    public List<UserDTO> getAllUsers() {
        return userRepo.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Register new user
    public UserDTO registerUser(RegisterDTO dto) {
        // Duplicate check
        if(userRepo.findByUsernameOrEmail(dto.getUsername(), dto.getEmail()).isPresent()) {
            throw new RuntimeException("Username or Email already exists");
        }

        // Role mapping
        Role role;
        try {
            role = (dto.getRole() != null) ? Role.valueOf(dto.getRole()) : Role.ROLE_USER;
        } catch (IllegalArgumentException e) {
            role = Role.ROLE_USER;
        }

        User user = new User(
                dto.getUsername(),
                dto.getEmail(),
                dto.getPassword(),
                role
        );

        User saved = userRepo.save(user);
        return mapToDTO(saved);
    }

    // Update user
    public UserDTO updateUser(Long id, RegisterDTO dto) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        if(dto.getRole() != null) {
            try {
                user.setRole(Role.valueOf(dto.getRole()));
            } catch (IllegalArgumentException e) {
                user.setRole(Role.ROLE_USER);
            }
        }
        User updated = userRepo.save(user);
        return mapToDTO(updated);
    }

    // Delete user
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
    public User getUserEntityById(Long id) {
    return userRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    // Get user by ID
    // public Optional<UserDTO> getUserById(Long id) {
    //     return userRepo.findById(id).map(this::mapToDTO);
    // }
}