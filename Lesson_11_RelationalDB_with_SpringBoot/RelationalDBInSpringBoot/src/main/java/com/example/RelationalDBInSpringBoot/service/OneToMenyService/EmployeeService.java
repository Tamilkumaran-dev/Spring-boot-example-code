package com.example.RelationalDBInSpringBoot.service.OneToMenyService;

import com.example.RelationalDBInSpringBoot.entity.OneToMany.Employee;
import com.example.RelationalDBInSpringBoot.repository.OneToManyRepo.EmployeeRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeService {

    private EmployeeRepo employeeRepo;

    public Employee addNewEmployee(Employee employee){
        return employeeRepo.save(employee);
    }

    public List<Employee> getAllEmployee(){
        return employeeRepo.findAll();
    }

}
