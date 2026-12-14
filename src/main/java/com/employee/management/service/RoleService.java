package com.employee.management.service;

import com.employee.management.entity.Role;
import com.employee.management.repository.RoleRepository;
import org.springframework.stereotype.Service;
import com.employee.management.entity.Permission;
import java.util.Set;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    // Get all roles
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    // Get role by ID
    public Role getRoleById(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Role not found"));
    }

    // Create role
    public Role saveRole(Role role) {

        if (roleRepository.existsByName(role.getName())) {
            throw new IllegalArgumentException("Role already exists");
        }

        return roleRepository.save(role);
    }

    // Update role
    public Role updateRole(Long id, Role role) {

        Role existingRole = getRoleById(id);

        roleRepository.findByName(role.getName())
                .filter(found -> !found.getId().equals(id))
                .ifPresent(found -> {
                    throw new IllegalArgumentException("Role name already exists");
                });

        existingRole.setName(role.getName());
        existingRole.setDescription(role.getDescription());

        return roleRepository.save(existingRole);
    }

    // Delete role
    public void deleteRole(Long id) {
        Role role = getRoleById(id);
        roleRepository.delete(role);
    }

    // Assign permissions to a role
    public Role assignPermissions(Long roleId, Set<Permission> permissions) {

        Role role = getRoleById(roleId);

        role.setPermissions(permissions);

        return roleRepository.save(role);
    }
}
