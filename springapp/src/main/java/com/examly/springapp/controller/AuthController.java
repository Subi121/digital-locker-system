// package com.examly.springapp.controller;


// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.web.bind.annotation.*;

// import java.util.Map;
// import java.util.Optional;

// import com.examly.springapp.dto.LoginDTO;
// import com.examly.springapp.dto.RegisterDTO;
// import com.examly.springapp.model.RevokedToken;
// import com.examly.springapp.model.Role;
// import com.examly.springapp.model.User;
// import com.examly.springapp.repository.RevokedTokenRepository;
// import com.examly.springapp.repository.UserRepo;
// import com.examly.springapp.security.JwtUtil;

// @RestController
// @RequestMapping("/auth")
// public class AuthController {

// 	@Autowired
// 	private JwtUtil jwtUtil;

// 	@Autowired
// 	private UserRepo userRepository;

// 	@Autowired
// 	private RevokedTokenRepository revokedTokenRepository;

// 	@Autowired
// 	private PasswordEncoder passwordEncoder;
	

// // Example usage when saving user



// 	@PostMapping("/register")
// 	public ResponseEntity<String> registerUser(@RequestBody RegisterDTO user) {
// 	    if (userRepository.findByUsername(user.getUsername()).isPresent()) {
// 	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username already exists!");
// 	    }
	    
// 	    user.setPassword(passwordEncoder.encode(user.getPassword()));

// 	    // Default role assignment
	    
	    

// 	    userRepository.save(user);
// 	    return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully!");
// 	}


// 	@PostMapping("/login")
// 	public ResponseEntity<?> login(@RequestBody LoginDTO user) {
// 		Optional<User> existingUser = userRepository.findByUsername(user.getUsername());

// 		if (existingUser.isPresent() && passwordEncoder.matches(user.getPassword(), existingUser.get().getPassword())) {
// 			return ResponseEntity.ok(Map.of(
// 				    "accessToken", jwtUtil.generateToken(existingUser.get().getUsername(), existingUser.get().getRole().name()), 
// 				    "refreshToken", jwtUtil.generateRefreshToken(existingUser.get().getUsername())
// 				));

// 		}
// 		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
// 	}

// 	@PostMapping("/logout")
// 	public ResponseEntity<String> logout(@RequestHeader("Authorization") String token,
// 			@RequestBody Map<String, String> request) {
// 		token = token.substring(7);
// 		revokedTokenRepository.save(new RevokedToken(token));

// 		String refreshToken = request.get("refreshToken");
// 		if (refreshToken != null) {
// 			revokedTokenRepository.save(new RevokedToken(refreshToken));
// 		}

// 		return ResponseEntity.ok("Logged out successfully.");
// 	}

// 	@PostMapping("/refresh")
// 	public ResponseEntity<?> refresh(@RequestBody Map<String, String> request) {
// 		String refreshToken = request.get("refreshToken");

// 		if (refreshToken == null || jwtUtil.isTokenExpired(refreshToken)) {
// 			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid or expired refresh token.");
// 		}

// 		String username = jwtUtil.getUsernameFromToken(refreshToken);

// 		return ResponseEntity.ok(Map.of("accessToken", jwtUtil.generateToken(username, username)));
// 	}

// }

package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

import com.examly.springapp.dto.LoginDTO;
import com.examly.springapp.dto.RegisterDTO;
import com.examly.springapp.model.RevokedToken;
import com.examly.springapp.model.Role;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.RevokedTokenRepository;
import com.examly.springapp.repository.UserRepo;
import com.examly.springapp.security.JwtUtil;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepo userRepository;

    @Autowired
    private RevokedTokenRepository revokedTokenRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // --- Register ---
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody RegisterDTO dto) {
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username already exists!");
        }
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email already exists!");
        }

        // Map DTO -> Entity
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.ROLE_USER); // default role

        userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully!");
    }
    // @PostMapping("/login")
    // public ResponseEntity<String> login(@RequestBody LoginDTO request) {
    //     System.out.println("kjhli");
    //     return ResponseEntity.ok("Login success");

    // }
    //this is login
//  // --- Login ---
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto) {
        // Find user by username OR email
        System.out.println("stat");
        Optional<User> existingUser = userRepository.findByUsernameOrEmail(dto.getUsernameOrEmail(), dto.getUsernameOrEmail());

        if (existingUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        User user = existingUser.get();

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        return ResponseEntity.ok(Map.of(
            "accessToken", jwtUtil.generateToken(user.getUsername(), user.getRole().name()),
            "refreshToken", jwtUtil.generateRefreshToken(user.getUsername())
        ));
    }
    // // --- Login ---
    // @PostMapping("/login")
    // public ResponseEntity<?> login(@RequestBody LoginDTO dto) {
    //     Optional<User> existingUser;

    //     // check login by username OR email
    //     if (dto.getUsernameOrEmail().contains("@")) {
    //         existingUser = userRepository.findByEmail(dto.getUsernameOrEmail());
    //     } else {
    //         existingUser = userRepository.findByUsername(dto.getUsernameOrEmail());
    //     }

    //     if (existingUser.isPresent() && passwordEncoder.matches(dto.getPassword(), existingUser.get().getPassword())) {
    //         User user = existingUser.get();
    //         return ResponseEntity.ok(Map.of(
    //             "accessToken", jwtUtil.generateToken(user.getUsername(), user.getRole().name()),
    //             "refreshToken", jwtUtil.generateRefreshToken(user.getUsername())
    //         ));
    //     }
    //     return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    // }

    // --- Logout ---
    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestHeader("Authorization") String token,
                                         @RequestBody Map<String, String> request) {
        token = token.substring(7); // remove "Bearer "
        revokedTokenRepository.save(new RevokedToken(token));

        String refreshToken = request.get("refreshToken");
        if (refreshToken != null) {
            revokedTokenRepository.save(new RevokedToken(refreshToken));
        }

        return ResponseEntity.ok("Logged out successfully.");
    }

    // --- Refresh ---
    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody Map<String, String> request) {
        String refreshToken = request.get("refreshToken");

        if (refreshToken == null || jwtUtil.isTokenExpired(refreshToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid or expired refresh token.");
        }

        String username = jwtUtil.getUsernameFromToken(refreshToken);
        User user = userRepository.findByUsername(username).orElseThrow();

        return ResponseEntity.ok(Map.of(
            "accessToken", jwtUtil.generateToken(user.getUsername(), user.getRole().name())
        ));
    }
}
