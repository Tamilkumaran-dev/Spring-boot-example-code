package org.example.Beans;

import org.example.Beans.WriterContainer.Pen;
import org.example.Beans.WriterContainer.Writer;

public class Student {


    private int rollNo;
    private String name;
    private Writer Write;

    public Student(){

    }

    public Student(int rollNo, String name, Writer write) {
        this.rollNo = rollNo;
        this.name = name;
        Write = write;
    }

    public void setWrite(Writer write) {
        Write = write;
    }

    public Writer getWrite() {
        return Write;
    }
}
