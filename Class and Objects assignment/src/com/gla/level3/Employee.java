package com.gla.level3;

public class Employee {
    public double ID;
    protected String department;
    private double salary;

    public Employee(double ID, String department, double salary){
        this.ID = ID;
        this.department = department;
        this.salary = salary;
    }
    public void setSalary(double newSalary){
        if(newSalary>= 0.0 ){
            this.salary=newSalary;
        }
    }
    public double getSalary(){
    return salary;
    }
}
class Manager extends Employee{
     public Manager(double ID, String department, double salary){
         super(ID, department, salary);
     }

     public void displayInfo(){
         System.out.println("Employee Id" +ID);
         System.out.println("DEPARTMENT" +department);
         System.out.println("Employee salary" +getSalary());
     }
}