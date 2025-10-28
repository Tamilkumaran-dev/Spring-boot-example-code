package com.example.DepartmentMS.Repository;


import com.example.DepartmentMS.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepo extends JpaRepository<Department,Integer> {

     Department findByDepartmentCode(String DepartmentCode);

}
