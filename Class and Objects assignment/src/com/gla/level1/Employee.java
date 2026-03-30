package com.gla.level1;

public class Employee {
    private String name;
    private int Id;
    private double Salary;

    public Employee(String name, int Id, double Salary){
        this.name = name;
        this.Id = Id;
        this.Salary = Salary;
    }
    public void displayDetails(){
        System.out.println("Employee name" +name);
        System.out.println("their ID" +Id);
        System.out.println("Salary" +Salary);
    }
    public static void main(String[] args){
        Employee emp1 = new Employee("Muskan" , 101, 500000);
        emp1.displayDetails();
    }
}
