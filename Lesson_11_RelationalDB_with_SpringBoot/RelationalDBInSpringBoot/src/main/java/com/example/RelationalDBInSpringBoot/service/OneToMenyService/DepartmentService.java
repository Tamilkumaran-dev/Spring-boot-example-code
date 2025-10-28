package com.example.RelationalDBInSpringBoot.service.OneToMenyService;

import com.example.RelationalDBInSpringBoot.entity.OneToMany.EmpDepartment;
import com.example.RelationalDBInSpringBoot.repository.OneToManyRepo.EmpDeptRepo;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DepartmentService {

   private EmpDeptRepo empDeptRepo;

   public EmpDepartment createNewDepartment(EmpDepartment empDepartment){
       return empDeptRepo.save(empDepartment);
   }

   public List<EmpDepartment> getAllDepartment(){
       return empDeptRepo.findAll();
   }
}
