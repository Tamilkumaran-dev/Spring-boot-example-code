package com.example.SpringSecurity.controller;


import com.example.SpringSecurity.entity.Roles;
import com.example.SpringSecurity.entity.User;
import com.example.SpringSecurity.service.RoleService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.management.relation.Role;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/admin")
public class RoleController {

    private RoleService roleService;

    @PostMapping("/addRole")
    public Roles insertRole(@RequestBody Roles roles){
        return roleService.insertRole(roles);
    }

    @GetMapping("/getAllRoles")
    public List<Roles> getAllRoles(){
        return roleService.getAllRoles();
    }

    @PutMapping("/update/{role}")
    public Roles updateRole(@RequestBody Roles roles, @PathVariable("role") String code){
            return roleService.updateRoles(code,roles);
    }

}
