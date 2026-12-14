package com.employee.management.controller;

import com.employee.management.entity.Role;
import com.employee.management.repository.PermissionRepository;
import com.employee.management.service.RoleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.employee.management.entity.Permission;

import java.util.HashSet;
import java.util.Set;

@Controller
@RequestMapping("/roles")
public class RoleController {

    private final RoleService roleService;
    private final PermissionRepository permissionRepository;

    public RoleController(RoleService roleService, PermissionRepository permissionRepository) {
        this.roleService = roleService;
        this.permissionRepository = permissionRepository;
    }

    // Display all roles
    @GetMapping
    public String listRoles(Model model) {
        model.addAttribute("roles", roleService.getAllRoles());
        return "role/role-list";
    }

    // Open Add Role page
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("role", new Role());
        return "role/add-role";
    }

    // Save Role
    @PostMapping("/save")
    public String saveRole(
            @ModelAttribute("role") Role role,
            RedirectAttributes redirectAttributes) {

        try {
            if (role.getId() == null) {
                roleService.saveRole(role);
            } else {
                roleService.updateRole(role.getId(), role);
            }

            redirectAttributes.addFlashAttribute(
                    "successMessage", "Role saved successfully!");

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", e.getMessage());
            return "redirect:/roles/new";
        }

        return "redirect:/roles";
    }

    // Edit Role
    @GetMapping("/edit/{id}")
    public String editRole(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("role", roleService.getRoleById(id));
        return "role/add-role";
    }

    // Delete Role
    @PostMapping("/delete/{id}")
    public String deleteRole(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        roleService.deleteRole(id);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Role deleted successfully!");

        return "redirect:/roles";
    }

    // Open permission assignment page
    @GetMapping("/assign-permissions/{id}")
    public String showAssignPermissions(
            @PathVariable Long id,
            Model model) {

        Role role = roleService.getRoleById(id);

        model.addAttribute("role", role);
        model.addAttribute(
                "permissions",
                permissionRepository.findAll());

        return "role/assign-permissions";
    }

    // Save assigned permissions
    @PostMapping("/assign-permissions/{id}")
    public String assignPermissions(
            @PathVariable Long id,
            @RequestParam(required = false) Set<Long> permissionIds,
            RedirectAttributes redirectAttributes) {

        Set<Permission> permissions = new HashSet<>();

        if (permissionIds != null) {
            permissions = new HashSet<>(
                    permissionRepository.findAllById(permissionIds));
        }

        roleService.assignPermissions(id, permissions);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Permissions assigned successfully!");

        return "redirect:/roles";
    }
}