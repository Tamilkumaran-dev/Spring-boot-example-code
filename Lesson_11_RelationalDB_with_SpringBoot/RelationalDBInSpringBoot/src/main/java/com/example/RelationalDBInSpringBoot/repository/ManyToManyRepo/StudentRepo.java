package com.example.RelationalDBInSpringBoot.repository.ManyToManyRepo;

import com.example.RelationalDBInSpringBoot.entity.ManyToMany.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {
}
