package com.example.RelationalDBInSpringBoot.controller.ManyToManyController;

import com.example.RelationalDBInSpringBoot.entity.ManyToMany.Student;
import com.example.RelationalDBInSpringBoot.service.ManyToManyService.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/student")
public class StudentController {

    private StudentService studentService;

    @PostMapping("/addNewStudent")
    public Student addNewStudent(@RequestBody Student student){
        return studentService.addStudent(student);
    }

    @GetMapping("/getAllUser")
    public List<Student> getAllStudent(){
        return studentService.getAllStudent();
    }

    @PutMapping("/enrollCourse")
    public Student enrollStudent(@RequestParam("studentId") int sId,@RequestParam("courseId") int cId){
        return studentService.updataStudent(sId,cId);
    }

}
