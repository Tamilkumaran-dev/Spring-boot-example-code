package com.example.RelationalDBInSpringBoot.repository;

import com.example.RelationalDBInSpringBoot.entity.UserBio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserBioRepo extends JpaRepository<UserBio,Integer> {
}
