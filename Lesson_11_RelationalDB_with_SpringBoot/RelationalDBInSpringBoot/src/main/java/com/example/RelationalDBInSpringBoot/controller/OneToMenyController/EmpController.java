package com.example.RelationalDBInSpringBoot.controller.OneToMenyController;


import com.example.RelationalDBInSpringBoot.entity.OneToMany.Employee;
import com.example.RelationalDBInSpringBoot.service.OneToMenyService.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/emp")
public class EmpController {

    private EmployeeService employeeService;

    @PostMapping("/addNewEmp")
    public ResponseEntity<Employee> addNewEmp(@RequestBody Employee employee){
        return new ResponseEntity<>(employeeService.addNewEmployee(employee), HttpStatus.CREATED);
    }

    @GetMapping("/getAllEmp")
    public ResponseEntity<List<Employee>> getAllEmp(){
        return new ResponseEntity<>(employeeService.getAllEmployee(),HttpStatus.OK);
    }
}
