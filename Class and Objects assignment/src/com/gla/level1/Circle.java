package com.gla.level1;

import java.util.concurrent.Callable;

public class Circle {
    private double radius;

public Circle(double radius){
    this.radius = radius;
}
public double calculateArea(){
    return Math.PI * radius * radius;
}
public double calculateCircumference(){
    return 2 * Math.PI * radius ;
}
public void displayDetails(){
    System.out.println("Radius of circle" +radius);
    System.out.println("Area " +calculateArea());
    System.out.println("Circumference" +calculateCircumference());
}
public static void main(String[] args){
    Circle cir1 = new Circle(22);
    cir1.displayDetails();

        }
    }


