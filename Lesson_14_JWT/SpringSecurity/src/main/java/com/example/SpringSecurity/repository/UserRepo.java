package com.example.SpringSecurity.repository;

import com.example.SpringSecurity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer>{

    User findByName(String name);

    User findByNameOrEmail(String name,String Email);

    boolean existsByEmail(String Email);
}
