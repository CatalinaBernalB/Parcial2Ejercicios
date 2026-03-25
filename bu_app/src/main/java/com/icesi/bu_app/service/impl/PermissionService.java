package com.icesi.bu_app.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.icesi.bu_app.model.Permission;
import com.icesi.bu_app.repository.IPermissionRepository;
import com.icesi.bu_app.service.IPermissionService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PermissionService implements IPermissionService{
    private final IPermissionRepository permissionRepository;

    @Override
    public Optional<Permission> findById(Integer id) {
        return permissionRepository.findById(id);
    }

    @Override
    public List<Permission> findAll() {
        return permissionRepository.findAll();
    }

    @Override
    public Permission save(Permission permission) {
        return permissionRepository.save(permission);
    }

    @Override
    public Permission update(Integer id, Permission permission) {
        Permission foundPermission = findById(id).orElseThrow(() -> new RuntimeException("Permission not found"));

        foundPermission.setName(permission.getName());
        
        return permissionRepository.save(foundPermission);
    }

    @Override
    public void delete(Integer id) {
        permissionRepository.deleteById(id);
    }
    
}
