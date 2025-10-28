package com.example.JWTDemo.repository;

import com.example.JWTDemo.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<UserModel,Long>{

    Optional<UserModel> findByEmail(String string);

}
