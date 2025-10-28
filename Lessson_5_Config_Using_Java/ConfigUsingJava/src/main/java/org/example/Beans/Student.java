package org.example.Beans;

import lombok.Data;
import org.example.Beans.WriterContainer.Writer;

@Data
public class Student {

    private int rollNo;
    private String name;
    private Writer Write;

    public Student(){
        System.out.println("Student bean is created");
    }

}
