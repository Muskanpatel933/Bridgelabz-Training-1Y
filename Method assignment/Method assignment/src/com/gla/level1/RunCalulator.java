package com.gla.level1;

import java.util.Scanner;

public class RunCalulator {
    public double calculatorNumOfRounds(double side1, double side2, double side3){
        double totalDistance = 5000;
        double perimeter = side1+side2+side3;
        double roundsNeeded = totalDistance/perimeter;
        return roundsNeeded;
        }
        public static void main(String[] args){
            Scanner sc= new Scanner(System.in);
            RunCalulator calculator=  new RunCalulator();
            System.out.println("Enter the side 1  ");
            double side1 = sc.nextDouble();
            System.out.println("Enter the side2");
            double side2 = sc.nextDouble();
            System.out.println("Enter the side3");
            double side3 = sc.nextDouble();
            double totalRounds = calculator.calculatorNumOfRounds(side1,side2,side3);
            System.out.println("the perimeter of the park is" +(side1 +side2+side3) + "m");
            System.out.println("The athelete complete" +totalRounds );
            }
    }

