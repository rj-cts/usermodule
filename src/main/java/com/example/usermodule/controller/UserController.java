package com.example.usermodule.controller;

import com.example.usermodule.dto.CreateUserRequest;
import com.example.usermodule.dto.UserDTO;
import com.example.usermodule.service.UserService;
import com.example.usermodule.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@Slf4j
@CrossOrigin(origins = "*", maxAge = 3600)
public class UserController {
    
    @Autowired
    private UserService userService;
    
    /**
     * Create a new user
     * POST /api/v1/users
     */
    @PostMapping
    public ResponseEntity<ApiResponse<UserDTO>> createUser(@Valid @RequestBody CreateUserRequest request) {
        log.info("POST request to create user with email: {}", request.getEmail());
        UserDTO userDTO = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(userDTO, "User created successfully", 201));
    }
    
    /**
     * Get user by ID
     * GET /api/v1/users/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserById(@PathVariable Long id) {
        log.info("GET request for user with id: {}", id);
        UserDTO userDTO = userService.getUserById(id);
        return ResponseEntity.ok(ApiResponse.success(userDTO, "User retrieved successfully", 200));
    }
    
    /**
     * Get user by email
     * GET /api/v1/users/email/{email}
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserByEmail(@PathVariable String email) {
        log.info("GET request for user with email: {}", email);
        UserDTO userDTO = userService.getUserByEmail(email);
        return ResponseEntity.ok(ApiResponse.success(userDTO, "User retrieved successfully", 200));
    }
    
    /**
     * Get all active users
     * GET /api/v1/users/active
     */
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllActiveUsers() {
        log.info("GET request for all active users");
        List<UserDTO> users = userService.getAllActiveUsers();
        return ResponseEntity.ok(ApiResponse.success(users, "Active users retrieved successfully", 200));
    }
    
    /**
     * Get all users
     * GET /api/v1/users
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllUsers() {
        log.info("GET request for all users");
        List<UserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(ApiResponse.success(users, "All users retrieved successfully", 200));
    }
    
    /**
     * Update user
     * PUT /api/v1/users/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> updateUser(@PathVariable Long id, @Valid @RequestBody CreateUserRequest request) {
        log.info("PUT request to update user with id: {}", id);
        UserDTO userDTO = userService.updateUser(id, request);
        return ResponseEntity.ok(ApiResponse.success(userDTO, "User updated successfully", 200));
    }
    
    /**
     * Delete user
     * DELETE /api/v1/users/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        log.info("DELETE request for user with id: {}", id);
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(ApiResponse.success(null, "User deleted successfully", 204));
    }
    
    /**
     * Search users
     * GET /api/v1/users/search?q=searchTerm
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<UserDTO>>> searchUsers(@RequestParam String q) {
        log.info("GET request to search users with term: {}", q);
        List<UserDTO> users = userService.searchUsers(q);
        return ResponseEntity.ok(ApiResponse.success(users, "Users found", 200));
    }
}
