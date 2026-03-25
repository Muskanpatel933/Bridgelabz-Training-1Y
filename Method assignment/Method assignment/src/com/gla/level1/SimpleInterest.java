package com.gla.level1;

import java.util.Scanner;

public class SimpleInterest {
    public double calculateSimpleInterest(double principle, double rate, double time){
        double interest = (principle* rate * time)/100;
        return interest;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        SimpleInterest calculator = new SimpleInterest();
        System.out.println("Enter principal amount");
        double principal = input.nextDouble();
        System.out.println("Enter the Rate");
        double rate= input.nextDouble();
        System.out.println("Enter the time");
        double time= input.nextDouble();
        double simpleInterest = calculator.calculateSimpleInterest(principal,rate,time);
        System.out.println("the simple interest is" +simpleInterest + "prinicipal" +principal + "rate of interest " +rate+ "and time " + time);
    }
}
