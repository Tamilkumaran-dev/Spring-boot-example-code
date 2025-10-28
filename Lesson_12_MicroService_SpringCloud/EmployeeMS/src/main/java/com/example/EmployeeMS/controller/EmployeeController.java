package com.example.EmployeeMS.controller;

import com.example.EmployeeMS.dto.EmpWithDeptDTO;
import com.example.EmployeeMS.dto.EmployeeDto;
import com.example.EmployeeMS.entity.Employee;
import com.example.EmployeeMS.service.EmployeeImpService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/empl")
public class EmployeeController {

    private EmployeeImpService employeeImpService;

    @PostMapping("/saveEmpl")
    public ResponseEntity<EmployeeDto> saveEmpl(@RequestBody  Employee employee){

        return new ResponseEntity<>(employeeImpService.saveEmployee(employee), HttpStatus.CREATED);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<EmpWithDeptDTO> getById(@PathVariable("id") Long id){

        return new ResponseEntity<>(employeeImpService.getEmployeeById(id),HttpStatus.OK);
    }

    @GetMapping("/getByDept/{code}")
    public ResponseEntity<List<EmployeeDto>> getEmpByDept(@PathVariable("code") String code){

        return new ResponseEntity<>(employeeImpService.getEmployeesByDeptCode(code),HttpStatus.OK);
    }




}
