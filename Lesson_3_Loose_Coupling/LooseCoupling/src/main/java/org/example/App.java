package org.example;

import org.example.Beans.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.sql.Struct;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("Config.xml");

        Student student1 = (Student) context.getBean("student1");
        Student student2 = (Student) context.getBean("student2");
        student1.getWrite().writeBy();
        student2.getWrite().writeBy();

    }
}
