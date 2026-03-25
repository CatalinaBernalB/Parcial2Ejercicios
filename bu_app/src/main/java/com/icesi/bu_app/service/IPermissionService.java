package com.icesi.bu_app.service;

import java.util.List;
import java.util.Optional;

import com.icesi.bu_app.model.Permission;

public interface IPermissionService {
    Optional<Permission> findById(Integer id);

    List<Permission> findAll();

    Permission save(Permission permission);

    Permission update(Integer id, Permission permission);

    void delete(Integer id);
}
