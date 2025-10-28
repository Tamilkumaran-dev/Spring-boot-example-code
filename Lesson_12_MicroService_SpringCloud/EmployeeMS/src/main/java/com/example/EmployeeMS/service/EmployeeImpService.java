package com.example.EmployeeMS.service;

import com.example.EmployeeMS.dto.DepartmentDTO;
import com.example.EmployeeMS.dto.EmpWithDeptDTO;
import com.example.EmployeeMS.dto.EmployeeDto;
import com.example.EmployeeMS.entity.Employee;
import com.example.EmployeeMS.repository.EmployeeRepo;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeImpService implements EmployeeService{

    private EmployeeRepo employeeRepo;
    private ModelMapper modelMapper;
    private RestTemplate restTemplate;

    @Override
    public EmployeeDto saveEmployee(Employee employee) {
        Employee employee1 = employeeRepo.save(employee);
        EmployeeDto employeeDto = modelMapper.map(employee1,EmployeeDto.class);
        return employeeDto;
    }

    @Override
    public EmpWithDeptDTO getEmployeeById(long id) {

        Employee employee = employeeRepo.findById(id).get();

        ResponseEntity<DepartmentDTO> responseEntity = restTemplate
                .getForEntity("http://localhost:8080/dept/getByCode/" + employee.getDepartmentCode(), DepartmentDTO.class);

        DepartmentDTO department = responseEntity.getBody();
        EmployeeDto employeeDto = modelMapper.map(employee,EmployeeDto.class);

        EmpWithDeptDTO empWithDeptDTO = new EmpWithDeptDTO(employeeDto,department);

        return  empWithDeptDTO;
    }

    @Override
    public List<EmployeeDto> getEmployeesByDeptCode(String code) {

        List<Employee> employees =  employeeRepo.findAllByDepartmentCode(code);

        List<EmployeeDto> employeeDtos = employees
                .stream()
                .map((employee -> modelMapper
                        .map(employee,EmployeeDto.class))).toList();


        return employeeDtos;
    }
}
