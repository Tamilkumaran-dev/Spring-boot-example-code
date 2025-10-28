package org.example.Beans;

import lombok.Data;
import lombok.Locked;
import lombok.Setter;
import org.example.Beans.WriterContainer.Writer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("Std3")
public class Student {

    @Setter
    @Value("5")
    private int rollNo;
    @Setter
    @Value("Tamil")
    private String name;

    @Setter
    @Autowired            //Field Injection.
    @Qualifier("Pen")
    private Writer Write;

    private Writer Writer2;

    public Student(){
        System.out.println("Student bean is created");
    }

    @Autowired
    @Qualifier("Pencil")
    public void setWriter2(Writer writer2) {
        Writer2 = writer2;
    }


    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public Writer getWrite() {
        return Write;
    }

    public Writer getWriter2() {
        return Writer2;
    }
}
