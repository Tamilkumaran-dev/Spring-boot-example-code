package com.example.DepartmentMS.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DeptWithEmplDto {

    private DepartmentDTO department;
    private List<EmployeeDto> employees;


}
