package org.example.Beans;

public class Student {

    private int rollNo;
    private String name;
    private int age;
    private Pen Write;

    Student(){
        System.out.println("Student beans was created");
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWrite(Pen write) {
        Write = write;
    }

    public void writeString(){
        System.out.println(getWrite().penType);
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Pen getWrite() {
        return Write;
    }
}
