package com.gla.level1;

import java.util.Scanner;

public class MaximumNumberOfHandshakes {
    public int  calculatorMaxHandshakes(int n) {
        int hanshakes = (n * (n - 1)) / 2;
        return hanshakes;
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        MaximumNumberOfHandshakes calculator = new MaximumNumberOfHandshakes();
        System.out.println("Enter the number of students");
        int n= sc.nextInt();
        int totalHanshakes = calculator.calculatorMaxHandshakes(n);
        System.out.println("For"  +n + "number of students" +totalHanshakes );
    }
    }

