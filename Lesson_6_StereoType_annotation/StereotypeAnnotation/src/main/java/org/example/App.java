package org.example;

import org.example.Beans.Student;
import org.example.Beans.Teacher;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);

        Student student =(Student) context.getBean("Std3");
        System.out.println(student.getRollNo());
        System.out.println(student.getName());
        student.getWrite().writeBy();

        //Constructor injection demo
        System.out.println("Constructor injection demo");
        Teacher teacher = context.getBean(Teacher.class);
        teacher.getWrite().writeBy();
    }
}
