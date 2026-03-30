package com.gla.level3;

import java.util.concurrent.Callable;

public class Course {
    private String name;
    private double time;
    private double fees;
    private static String instituteName = "GLA University Mathura";

    public Course(String name, double time, double fees){
        this.name = name;
        this.time = time;
        this.fees = fees;

    }
    public void displayCourseDetails(){
        System.out.println("Course name" +name);
        System.out.println("Course duration" +time);
        System.out.println("Course fees" +fees);
        System.out.println("Institute name" +instituteName);
    }
    public static void updateInstituteName(String newName){
        instituteName = newName;
    }
    public static void main(String[] args){
       Course c1= new Course("Data analytice", 8, 60000);
       Course c2= new Course("AIMl" , 8, 80000);
       c1.displayCourseDetails();
       c2.displayCourseDetails();
       Course.updateInstituteName("Oxford university");
        c1.displayCourseDetails();
        c2.displayCourseDetails();
            }
        }
