package com.example.DepartmentMS.Service;

import com.example.DepartmentMS.Entity.Department;
import com.example.DepartmentMS.dto.DepartmentDTO;
import com.example.DepartmentMS.dto.DeptWithEmplDto;

public interface DepartmentServiceInterface {

    DepartmentDTO addNewDepartment(Department department);

    DeptWithEmplDto getDepartmentByCode(String DepartmentCode);
}
