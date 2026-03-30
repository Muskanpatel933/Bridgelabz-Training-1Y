package com.gla.level3;

public class Student {
    public int rollnum;
    protected String name;
    private double CGPA;

    public Student(int rollnum, String name, double CGPA) {
        this.rollnum = rollnum;
        this.name = name;
        this.CGPA = CGPA;
    }

    public double getCGPA() {
        return CGPA;
    }

    public void setCGPA(double newCGPA) {
        if (newCGPA >= 0.0 && newCGPA <= 10.0) {
            this.CGPA = newCGPA;
        }
    }
}
class PostgraduateStudent extends Student{

    public PostgraduateStudent (int rollnum, String name, double CGPA) {
    super(rollnum ,name,CGPA);
    }

    public void displayInfo() {
        System.out.println("Postgraduate student" + name);
        System.out.println("Roll Number" +rollnum);
        System.out.println("Post graduate CGPA" + getCGPA());
    }
}

