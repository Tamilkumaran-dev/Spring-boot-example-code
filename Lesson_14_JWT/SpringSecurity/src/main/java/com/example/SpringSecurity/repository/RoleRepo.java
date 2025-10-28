package com.example.SpringSecurity.repository;

import com.example.SpringSecurity.entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;



public interface RoleRepo extends JpaRepository<Roles,Integer> {

    Roles findByRole(String roles);

}
