package com.example.RelationalDBInSpringBoot.repository.ManyToManyRepo;

import com.example.RelationalDBInSpringBoot.entity.ManyToMany.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepo extends JpaRepository<Course,Integer> {
}
