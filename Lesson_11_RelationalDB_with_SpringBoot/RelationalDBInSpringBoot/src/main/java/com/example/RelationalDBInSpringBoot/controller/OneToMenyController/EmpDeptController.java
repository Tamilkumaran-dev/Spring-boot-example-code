package com.example.RelationalDBInSpringBoot.controller.OneToMenyController;

import com.example.RelationalDBInSpringBoot.entity.OneToMany.EmpDepartment;
import com.example.RelationalDBInSpringBoot.service.OneToMenyService.DepartmentService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/dept")
public class EmpDeptController {

   private DepartmentService departmentService;


   @PostMapping("/addNewDept")
    public ResponseEntity<EmpDepartment> addNewDept(@RequestBody EmpDepartment empDepartment){
       return new ResponseEntity<>(departmentService.createNewDepartment(empDepartment), HttpStatus.CREATED);
   }

   @GetMapping("/getAllDept")
    public ResponseEntity<List<EmpDepartment>> getAllDept(){
       return new ResponseEntity<>(departmentService.getAllDepartment(),HttpStatus.OK);
   }

}
