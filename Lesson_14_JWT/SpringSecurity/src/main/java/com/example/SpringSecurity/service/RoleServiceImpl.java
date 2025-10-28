package com.example.SpringSecurity.service;

import com.example.SpringSecurity.entity.Roles;
import com.example.SpringSecurity.entity.User;
import com.example.SpringSecurity.repository.RoleRepo;
import com.example.SpringSecurity.repository.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
public class RoleServiceImpl implements RoleService{

    private RoleRepo roleRepo;
    private UserRepo userRepo;

    @Override
    public Roles insertRole(Roles role) {
        System.out.println();
        return roleRepo.save(role);
    }

    @Override
    public List<Roles> getAllRoles() {
        return roleRepo.findAll();
    }

    @Override
    public Roles updateRoles( String code, Roles roles) {
        Roles role = roleRepo.findByRole(code);
        System.out.println(role.getRole());
        List<User> users = role.getUsers();
        for(User user : roles.getUsers()){
            users.add(user);
        }
        role.setUsers(users);

        return roleRepo.save(role);
    }


}
