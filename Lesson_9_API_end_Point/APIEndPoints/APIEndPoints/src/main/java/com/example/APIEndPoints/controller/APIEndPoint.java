package com.example.APIEndPoints.controller;


import com.example.APIEndPoints.Models.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@RestController
public class APIEndPoint {

    @GetMapping("/")
    public ResponseEntity<String> TextRequestMethod(){
        return new ResponseEntity<>("This is the first Get request", HttpStatus.CREATED);
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudent(){
        Student std1 = new Student(1,"Tamil");
        Student std2 = new Student(2,"Kumaran");
        Student std3 = new Student(3,"Akash");

        List<Student> allStudent = List.of(std1,std2,std3);

        return new ResponseEntity<>(allStudent,HttpStatus.OK);
    }

    @GetMapping("/studentById")
    public ResponseEntity<Student> getStudentById(@RequestParam int Id){
        Student std1 = new Student(1,"Tamil");
        Student std2 = new Student(2,"Kumaran");
        Student std3 = new Student(3,"Akash");

        List<Student> allStudent = List.of(std1,std2,std3);

        Student stdById = new Student();

        for(Student  std: allStudent ){
            if(std.getRollNo() == Id){
               stdById = std;
            }
        }
        return new ResponseEntity<>(stdById,HttpStatus.OK);
    }

    @PostMapping("/addStudent")
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
        Student student1 = student;
        return new ResponseEntity<>(student1,HttpStatus.CREATED);
    }

    @PutMapping("/Update/{Id}")
    public ResponseEntity<List<Student>> updateStudent(@PathVariable("Id") int id, @RequestBody Student student){

        Student std1 = new Student(1,"Tamil");
        Student std2 = new Student(2,"Kumaran");
        Student std3 = new Student(3,"Akash");

        List<Student> allStudent = List.of(std1,std2,std3);

        Iterator<Student> iterator = allStudent.iterator();

     while (iterator.hasNext()){
         Student std = (Student) iterator.next();
         if(std.getRollNo() == id){
             std.setName(student.getName());
         }
     }
        return new ResponseEntity<>(allStudent,HttpStatus.OK);
    }

    @DeleteMapping("/delete/{Id}")
    public ResponseEntity<List<Student>> deletestudent(@PathVariable("Id") int id){
        Student std1 = new Student(1,"Tamil");
        Student std2 = new Student(2,"Kumaran");
        Student std3 = new Student(3,"Akash");

        List<Student> allStudent = new ArrayList(List.of(std1,std2,std3));

        Iterator<Student> iterator = allStudent.iterator();

        while (iterator.hasNext()){
            Student std = (Student) iterator.next();
            if(std.getRollNo() == id){
              iterator.remove();
            }
        }
        return new ResponseEntity<>(allStudent,HttpStatus.OK);
    }
}
