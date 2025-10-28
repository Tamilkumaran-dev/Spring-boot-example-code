package com.example.SpringSecurity.service;


import com.example.SpringSecurity.entity.Roles;

import javax.management.relation.Role;
import java.util.List;

public interface RoleService {

    Roles insertRole(Roles role);

    List<Roles> getAllRoles();

    Roles updateRoles(String code, Roles roles);

}
