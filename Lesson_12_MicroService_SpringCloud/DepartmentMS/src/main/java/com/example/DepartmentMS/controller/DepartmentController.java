package com.example.DepartmentMS.controller;

import com.example.DepartmentMS.Entity.Department;
import com.example.DepartmentMS.Service.DepartmentService;
import com.example.DepartmentMS.dto.DepartmentDTO;
import com.example.DepartmentMS.dto.DeptWithEmplDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@Data
@RequestMapping("/dept")
public class DepartmentController {

    private DepartmentService departmentService;


    @PostMapping("/addDept")
    public ResponseEntity<DepartmentDTO> addDept(@RequestBody Department department){

        DepartmentDTO departmentDTO = departmentService.addNewDepartment(department);

        return new ResponseEntity<>(departmentDTO,HttpStatus.CREATED);

    }

    @GetMapping("/getByCode/{code}")
    public ResponseEntity<DeptWithEmplDto> getByCode(@PathVariable("code") String code){

        DeptWithEmplDto departmentDTO = departmentService.getDepartmentByCode(code);
        return new ResponseEntity<>(departmentDTO,HttpStatus.OK);
    }
}
