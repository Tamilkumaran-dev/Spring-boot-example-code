package org.example;

import org.example.Beans.Student;
import org.example.Beans.WriterContainer.Pen;
import org.example.Beans.WriterContainer.Pencil;
import org.example.Beans.WriterContainer.Writer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class Config {


    //Hard coding
    @Bean(name = "Std1")
    public Student student1(){
        Student std = new Student();
        std.setName("Tamil");
        std.setRollNo(1);
        std.setWrite(pen());
        return std;
    }

    //using autowired
    @Bean(name = "Std2")
    public Student student2(@Autowired Pencil Write){
        Student std = new Student();
        std.setName("kuamran");
        std.setRollNo(2);
        std.setWrite(Write);
        return std;
    }

    //using loosely coupled
    @Bean(name = "Std3")
    public Student student3(@Autowired @Qualifier("pen") Writer Write){
        Student std = new Student();
        std.setName("kuamran");
        std.setRollNo(2);
        std.setWrite(Write);
        return std;
    }

    @Bean
    public Pen pen(){
        return new Pen();
    }
    @Bean
    @Primary
    public Pencil pencil(){
        return new Pencil();
    }


}
