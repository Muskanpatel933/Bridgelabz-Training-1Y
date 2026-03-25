package com.gla.level2;

import java.util.Scanner;

public class FactorsOfNum {
    public static int[] findFactors(int num){
        int count =0;
        for(int i=1; i<=num; i++){
            if(num%i==0) count++;
        }
        int[] factors = new int[count];
        int index =0;
        for(int i=1; i<=num; i++){
            if(num %i==0){
                factors[index++]=i;
            }
        }
        return factors;
    }
    public static int calculatorSum(int[] factors){
        int sum=0;
        for(int f: factors)sum +=f;
        return sum;
    }
    public static long calculateProduct(int[] factors){
        long product =1;
        for(int f: factors)product *=f;
        return product;
    }
    public static double calculatorSumOfSquared(int[] factors){
        double sumSquares =0;
        for(int f : factors){
            sumSquares +=Math.pow(f,2);
        }
        return sumSquares;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number to find its factors");
        int num = input.nextInt();
        int[] factorsArray= findFactors(num);
        System.out.println("Factors");
        for(int f : factorsArray)
            System.out.println(f+ "");
        System.out.println("sum of factors" + calculateProduct(factorsArray));
        System.out.println("sum of square of factors" + calculatorSumOfSquared(factorsArray));
    }
}
