package com.example.RelationalDBInSpringBoot.service.ManyToManyService;


import com.example.RelationalDBInSpringBoot.entity.ManyToMany.Course;
import com.example.RelationalDBInSpringBoot.entity.ManyToMany.Student;
import com.example.RelationalDBInSpringBoot.repository.ManyToManyRepo.CourseRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CourseService {

    private CourseRepo courseRepo;

    public Course addCourse(Course course){
        return courseRepo.save(course);
    }

    public List<Course> getAllCourse(){
        return courseRepo.findAll();
    }

    public List<Student> GetEnrolledStudent(int id){
        Course course = courseRepo.getById(id);

        return course.getStudents_enrolled();
    }
}
