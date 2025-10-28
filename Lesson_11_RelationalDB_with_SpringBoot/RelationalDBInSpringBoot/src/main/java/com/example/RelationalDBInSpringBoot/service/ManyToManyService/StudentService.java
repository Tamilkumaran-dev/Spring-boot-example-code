package com.example.RelationalDBInSpringBoot.service.ManyToManyService;


import com.example.RelationalDBInSpringBoot.entity.ManyToMany.Course;
import com.example.RelationalDBInSpringBoot.entity.ManyToMany.Student;
import com.example.RelationalDBInSpringBoot.repository.ManyToManyRepo.CourseRepo;
import com.example.RelationalDBInSpringBoot.repository.ManyToManyRepo.StudentRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class StudentService {

    private StudentRepo studentRepo;
    private CourseRepo courseRepo;

    public Student addStudent(Student student){
        return studentRepo.save(student);
    }

    public List<Student> getAllStudent(){
        return studentRepo.findAll();
    }

    public Student updataStudent(int studentId,int courseId){
        Student student = studentRepo.getById(studentId);
        Course course = courseRepo.getById(courseId);

        List<Course> studentCourse = student.getCourse();
        studentCourse.add(course);
        student.setCourse(studentCourse);


        System.out.println(student.getName());
        System.out.println(course.getCourse());

        return studentRepo.save(student);
     }
}
