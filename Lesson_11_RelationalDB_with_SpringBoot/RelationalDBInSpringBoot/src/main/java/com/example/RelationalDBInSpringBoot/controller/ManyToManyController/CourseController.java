package com.example.RelationalDBInSpringBoot.controller.ManyToManyController;

import com.example.RelationalDBInSpringBoot.entity.ManyToMany.Course;
import com.example.RelationalDBInSpringBoot.entity.ManyToMany.Student;
import com.example.RelationalDBInSpringBoot.service.ManyToManyService.CourseService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/course")
public class CourseController {

    private CourseService courseService;

    @PostMapping("/addNewCourse")
    public Course addNewCourse(@RequestBody Course course){
        return courseService.addCourse(course);
    }

    @GetMapping("/getAllCourse")
    public List<Course> getAllCourse(){
        return courseService.getAllCourse();
    }

    @GetMapping("/{id}/studentEnrolled")
    public List<Student> getEnrolledStudent(@PathVariable("id") int id){
        System.out.println(id);
        return courseService.GetEnrolledStudent(id);
    }
}
