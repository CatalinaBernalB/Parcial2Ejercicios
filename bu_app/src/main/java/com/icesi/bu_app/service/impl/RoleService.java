package com.icesi.bu_app.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.icesi.bu_app.model.Permission;
import com.icesi.bu_app.model.Role;
import com.icesi.bu_app.model.RolePermission;
import com.icesi.bu_app.repository.IPermissionRepository;
import com.icesi.bu_app.repository.IRolePermissionRepository;
import com.icesi.bu_app.repository.IRoleRepository;
import com.icesi.bu_app.service.IRoleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleService implements IRoleService{
    private final IRoleRepository roleRepository;
    private final IRolePermissionRepository rolePermissionRepository;
    private final IPermissionRepository permissionRepository;


    @Override
    public Role findById(Integer id) {
        return roleRepository.findById(id).orElseThrow(() -> new RuntimeException("Role not found"));
    }

    @Override
    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    @Override
    public Role save(Role role, List<Integer> permissionIds) {

        if (permissionIds == null || permissionIds.isEmpty()) {
            throw new RuntimeException("Role must have at least one permission");
        }

        Role savedRole = roleRepository.save(role);

        List<RolePermission> relations = permissionIds.stream().map(permissionId -> {
            Permission permission = permissionRepository.findById(permissionId).orElseThrow(() -> new RuntimeException("Permission not found"));

            RolePermission rp = new RolePermission();
            rp.setRole(savedRole);
            rp.setPermission(permission);

            return rp;

        }).toList();

        rolePermissionRepository.saveAll(relations);

        return savedRole;
    }

    @Override
    public Role update(Integer id, Role role) {
        Role foundRole = findById(id);
        foundRole.setType(role.getType());

        return roleRepository.save(foundRole);
    }
    
    @Override
    public void delete(Integer id) {
       roleRepository.deleteById(id);
    }
}
