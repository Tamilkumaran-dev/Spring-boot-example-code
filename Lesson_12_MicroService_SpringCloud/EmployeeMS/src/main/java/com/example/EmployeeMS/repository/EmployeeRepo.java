package com.example.EmployeeMS.repository;

import com.example.EmployeeMS.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepo extends JpaRepository<Employee,Long> {

    List<Employee> findAllByDepartmentCode(String DepartmentCode);

}
