package com.budgetwise.service;

import com.budgetwise.model.User;
import com.budgetwise.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Get the currently logged-in user's profile
    public User getUserProfile() {
        User currentUser = getCurrentUser();
        return currentUser;
    }

    // Update the currently logged-in user's profile
    public User updateProfile(BigDecimal monthlyIncome, BigDecimal savingsTarget, BigDecimal targetExpenses) {
        User currentUser = getCurrentUser();

        if (monthlyIncome != null) currentUser.setMonthlyIncome(monthlyIncome);
        if (savingsTarget != null) currentUser.setSavingsTarget(savingsTarget);
        if (targetExpenses != null) currentUser.setTargetExpenses(targetExpenses);

        // You can also update profileComplete flag based on your logic
        currentUser.setProfileComplete(true);

        return userRepository.save(currentUser);
    }

    // Helper method to get current logged-in user
    private User getCurrentUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email;

        if (principal instanceof UserDetails) {
            email = ((UserDetails) principal).getUsername(); // get email because UserDetails username = email
        } else {
            email = principal.toString();
        }

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
