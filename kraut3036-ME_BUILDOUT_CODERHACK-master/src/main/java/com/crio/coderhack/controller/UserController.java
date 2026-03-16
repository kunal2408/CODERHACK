package com.crio.coderhack.controller;

import com.crio.coderhack.entity.User;
import com.crio.coderhack.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/coderhack/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Create User
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody Map<String, String> request) {
        String userId = request.get("userId");
        String username = request.get("username");

        return ResponseEntity.ok(
                userService.registerUser(userId, username)
        );
    }

    // Get User by ID
    @GetMapping("/{userId}")
    public ResponseEntity<User> getUser(@PathVariable String userId) {
        return ResponseEntity.ok(userService.fetchUserById(userId));
    }

    // Get All Users (Sorted by Score)
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.fetchAllUsersSortedByScore());
    }

    // Update Score Only
    @PutMapping("/{userId}")
    public ResponseEntity<User> updateScore(
            @PathVariable String userId,
            @RequestBody Map<String, Integer> request) {

        if (!request.containsKey("score") || request.size() != 1) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(
                userService.updateUserScore(userId, request.get("score"))
        );
    }

    // Delete User
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable String userId) {
        userService.removeUser(userId);
        return ResponseEntity.noContent().build();
    }
}
