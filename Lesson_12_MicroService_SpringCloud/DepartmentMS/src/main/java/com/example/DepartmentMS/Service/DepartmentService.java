package com.example.DepartmentMS.Service;


import com.example.DepartmentMS.Entity.Department;
import com.example.DepartmentMS.Repository.DepartmentRepo;
import com.example.DepartmentMS.dto.DepartmentDTO;
import com.example.DepartmentMS.dto.DeptWithEmplDto;
import com.example.DepartmentMS.dto.EmployeeDto;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DepartmentService implements DepartmentServiceInterface{

   private DepartmentRepo departmentRepo;
    private ModelMapper modelMapper;
    private ApiClient apiClient;


    @Override
    public DepartmentDTO addNewDepartment(Department department) {
            Department department1 = departmentRepo.save(department);
            DepartmentDTO departmentDTO1 = modelMapper.map(department1,DepartmentDTO.class);
        return departmentDTO1;
    }

    @Override
    public DeptWithEmplDto getDepartmentByCode(String departmentCode) {

        // using the ApiClient abstract method
        List<EmployeeDto> employees = apiClient.getEmpByDept(departmentCode);

        Department department = departmentRepo.findByDepartmentCode(departmentCode);

        DepartmentDTO departmentDTO = modelMapper.map(department,DepartmentDTO.class);

        DeptWithEmplDto deptWithEmpl = new DeptWithEmplDto(departmentDTO,employees);
        return deptWithEmpl;
    }
}
