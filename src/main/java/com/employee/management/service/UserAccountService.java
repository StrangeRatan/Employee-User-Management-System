package com.employee.management.service;

import com.employee.management.entity.UserAccount;
import com.employee.management.repository.UserAccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserAccountService {

    private final UserAccountRepository userAccountRepository;
    private final PasswordEncoder passwordEncoder;

    public UserAccountService(
            UserAccountRepository userAccountRepository,
            PasswordEncoder passwordEncoder) {
        this.userAccountRepository = userAccountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserAccount> getAllUserAccounts() {
        return userAccountRepository.findAll();
    }

    public UserAccount getUserAccountById(Long id) {
        return userAccountRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User account not found"));
    }

    public UserAccount createUserAccount(UserAccount userAccount) {

        if (userAccountRepository.existsByUsername(
                userAccount.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userAccountRepository.existsByEmail(
                userAccount.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Encrypt password before saving
        userAccount.setPassword(
                passwordEncoder.encode(userAccount.getPassword()));

        return userAccountRepository.save(userAccount);
    }

    public void deleteUserAccount(Long id) {
        userAccountRepository.deleteById(id);
    }
}