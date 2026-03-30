package com.gla.level2;

public class Student {
    private String name;
    private int rollNum;
    private double marks;

    public Student(String name, int rollNum,double marks){
        this.name = name;
        this.rollNum = rollNum;
        this.marks = marks;
    }
    public String calculateGrade(){
        if(marks >= 90){
            return "A+";
        } else if(marks >= 80){
            return "A";
        } else if (marks >= 70){
            return "B";
        } else if(marks >= 60){
            return "C";
        } else {
            return "D";
        }
    }
    public void displayReport(){
        System.out.println("Student name" +name);
        System.out.println("Roll num" +rollNum);
        System.out.println("Marks" +marks);
        System.out.println("Grade" + calculateGrade());
    }
    public static void main(String[] args){
        Student s1= new Student("Ritika", 101, 99);
        Student s2= new Student("mira" , 94, 67);

        s1.displayReport();
        s2.displayReport();

    }
}
