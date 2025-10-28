package org.example;

import org.example.Beans.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);

        Student student =(Student) context.getBean("Std3");
        student.setRollNo(1);
        System.out.println("Student1 " + student.getRollNo());

        Student student2 =(Student) context.getBean("Std3");
        System.out.println("Student2 " + student2.getRollNo());

    }
}
