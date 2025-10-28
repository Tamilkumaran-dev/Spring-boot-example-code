package com.example.RelationalDBInSpringBoot.repository.OneToManyRepo;

import com.example.RelationalDBInSpringBoot.entity.OneToMany.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee,Integer> {
}
