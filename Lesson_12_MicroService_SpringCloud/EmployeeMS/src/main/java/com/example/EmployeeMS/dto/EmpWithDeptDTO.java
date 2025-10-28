package com.example.EmployeeMS.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmpWithDeptDTO {

    private EmployeeDto employee;
    private DepartmentDTO department;

}
