package com.example.DepartmentMS.Service;

import com.example.DepartmentMS.dto.EmployeeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "EmployeeMS", url = "http://localhost:8081")
public interface ApiClient {

    @GetMapping("/empl/getByDept/{code}")
    List<EmployeeDto> getEmpByDept(@PathVariable("code") String code);
}
