package com.employee.management.controller;

import com.employee.management.entity.UserAccount;
import com.employee.management.repository.EmployeeRepository;
import com.employee.management.repository.RoleRepository;
import com.employee.management.service.UserAccountService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user-accounts")
public class UserAccountController {

    private final UserAccountService userAccountService;
    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;

    public UserAccountController(
            UserAccountService userAccountService,
            EmployeeRepository employeeRepository,
            RoleRepository roleRepository) {

        this.userAccountService = userAccountService;
        this.employeeRepository = employeeRepository;
        this.roleRepository = roleRepository;
    }

    // Display all user accounts
    @GetMapping
    public String listUserAccounts(Model model) {
        model.addAttribute("userAccounts",
                userAccountService.getAllUserAccounts());

        return "user-account/user-account-list";
    }

    // Open create account form
    @GetMapping("/new")
    public String showCreateForm(Model model) {

        model.addAttribute("employees",
                employeeRepository.findAll());

        model.addAttribute("roles",
                roleRepository.findAll());

        return "user-account/add-user-account";
    }

    // Save new user account
    @PostMapping("/save")
    public String saveUserAccount(
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam Long employeeId,
            @RequestParam Long roleId) {

        UserAccount userAccount = new UserAccount();

        userAccount.setUsername(username);
        userAccount.setEmail(email);
        userAccount.setPassword(password);

        userAccount.setEmployee(
                employeeRepository.findById(employeeId)
                        .orElseThrow(() ->
                                new RuntimeException("Employee not found")));

        userAccount.setRole(
                roleRepository.findById(roleId)
                        .orElseThrow(() ->
                                new RuntimeException("Role not found")));

        userAccountService.createUserAccount(userAccount);

        return "redirect:/user-accounts";
    }

    // Delete user account
    @PostMapping("/delete/{id}")
    public String deleteUserAccount(@PathVariable Long id) {

        userAccountService.deleteUserAccount(id);

        return "redirect:/user-accounts";
    }
}