package com.example.EmployeeMS.service;

import com.example.EmployeeMS.dto.EmpWithDeptDTO;
import com.example.EmployeeMS.dto.EmployeeDto;
import com.example.EmployeeMS.entity.Employee;

import java.util.List;

public interface EmployeeService {

    EmployeeDto saveEmployee(Employee employee);

    EmpWithDeptDTO getEmployeeById(long id);

    List<EmployeeDto> getEmployeesByDeptCode(String code);

}
