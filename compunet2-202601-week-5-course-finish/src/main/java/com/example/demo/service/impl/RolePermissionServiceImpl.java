package com.example.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Permission;
import com.example.demo.model.Role;
import com.example.demo.model.RolePermission;
import com.example.demo.repository.IPermissionRepository;
import com.example.demo.service.IRolePermissionService;

import jakarta.transaction.Transactional;

@Service   
public class RolePermissionServiceImpl implements IRolePermissionService{

    private RoleServiceImpl roleServiceImpl;
    private IPermissionRepository permissionRepository;

    @Override
    @Transactional(rollbackOn = Exception.class)
    public List<RolePermission> addPermissionToRole(Integer roleId, List<Integer> permissionIds) {
        Role role = roleServiceImpl.findById(roleId);
       
        
        for(Integer permissionId : permissionIds){
            Permission permission = permissionRepository.findById(permissionId);
            
        }

    }

}



