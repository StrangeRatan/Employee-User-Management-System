package com.employee.management.service;

import com.employee.management.entity.Permission;
import com.employee.management.repository.PermissionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionService {

    private final PermissionRepository permissionRepository;

    public PermissionService(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    // Get all permissions
    public List<Permission> getAllPermissions() {
        return permissionRepository.findAll();
    }

    // Get permission by ID
    public Permission getPermissionById(Long id) {
        return permissionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Permission not found"));
    }

    // Save permission
    public Permission savePermission(Permission permission) {

        if (permission.getId() == null &&
                permissionRepository.existsByName(permission.getName())) {
            throw new RuntimeException("Permission already exists");
        }

        return permissionRepository.save(permission);
    }

    // Delete permission
    public void deletePermission(Long id) {
        permissionRepository.deleteById(id);
    }
}