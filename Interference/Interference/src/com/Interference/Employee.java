package com.Interference;

public class Employee {
        String name;
        int id;
        double salary;

        Employee(String name, int id, double salary) {
            this.name = name;
            this.id = id;
            this.salary = salary;
        }

        void displayDetails() {
            System.out.println("Name: " + name);
            System.out.println("ID: " + id);
            System.out.println("Salary: " + salary);
        }
    }

    class Manager extends Employee {
        int teamSize;

        Manager(String name, int id, double salary, int teamSize) {
            super(name, id, salary);
            this.teamSize = teamSize;
        }

        void displayDetails() {
            super.displayDetails();
            System.out.println("Team Size: " + teamSize);
        }
    }

    class Developer extends Employee {
        String programmingLanguage;

        Developer(String name, int id, double salary, String programmingLanguage) {
            super(name, id, salary);
            this.programmingLanguage = programmingLanguage;
        }

        void displayDetails() {
            super.displayDetails();
            System.out.println("Programming Language: " + programmingLanguage);
        }
    }

    class Intern extends Employee {
        int duration;

        Intern(String name, int id, double salary, int duration) {
            super(name, id, salary);
            this.duration = duration;
        }

        void displayDetails() {
            super.displayDetails();
            System.out.println("Internship Duration (months): " + duration);
        }
    }

     class EmployeeManagementSystem {
        public static void main(String[] args) {
            Manager m = new Manager("Muskan", 101, 50000, 5);
            Developer d = new Developer("Amit", 102, 40000, "Java");
            Intern i = new Intern("Riya", 103, 10000, 6);

            m.displayDetails();
            System.out.println();
            d.displayDetails();
            System.out.println();
            i.displayDetails();
        }
    }

