package com.budgetwise.controller;

import com.budgetwise.model.User;
import com.budgetwise.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public ResponseEntity<User> getProfile() {
        return ResponseEntity.ok(userService.getUserProfile());
    }

    @PutMapping("/profile")
    public ResponseEntity<User> updateProfile(@RequestBody Map<String, BigDecimal> profileData) {
        User updatedUser = userService.updateProfile(
                profileData.get("monthlyIncome"),
                profileData.get("savingsTarget"),
                profileData.get("targetExpenses")
        );
        return ResponseEntity.ok(updatedUser);
    }
}