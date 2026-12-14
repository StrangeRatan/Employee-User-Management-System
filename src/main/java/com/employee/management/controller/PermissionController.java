package com.employee.management.controller;

import com.employee.management.entity.Permission;

import com.employee.management.service.PermissionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/permissions")
public class PermissionController {

    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    // Display all permissions
    @GetMapping
    public String listPermissions(Model model) {
        model.addAttribute("permissions",
                permissionService.getAllPermissions());

        return "permission/permission-list";
    }

    // Open add permission page
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("permission", new Permission());

        return "permission/add-permission";
    }

    // Save permission
    @PostMapping("/save")
    public String savePermission(
            @ModelAttribute Permission permission) {

        permissionService.savePermission(permission);

        return "redirect:/permissions";
    }

    // Edit permission
    @GetMapping("/edit/{id}")
    public String editPermission(
            @PathVariable Long id, Model model) {

        model.addAttribute("permission",
                permissionService.getPermissionById(id));

        return "permission/add-permission";
    }

    // Delete permission
    @PostMapping("/delete/{id}")
    public String deletePermission(@PathVariable Long id) {

        permissionService.deletePermission(id);

        return "redirect:/permissions";
    }
}