package com.gla.level3;

import java.util.Scanner;

public class NumberChecker {
    public static int countDigits(int number){
        return String.valueOf(Math.abs(number)).length();
    }
    public static int[] storeDigits(int number){
        int count = countDigits(number);
        int[] digits = new int[count];
        int temp = Math.abs(number);
        for(int i = count-1; i>=0; i--){
            digits[i] = temp %10;
            temp /=10;
        }
        return digits;
    }
    public static boolean isDuckNumber(int[] digits){
        for(int digit : digits){
            if(digit ==0){
                return true;
            }
        }
        return false;
    }
    public static boolean isArmstrongNumber(int number){
        int[] digits =  storeDigits(number);
        int power = digits.length;
        int sum =0;
        for(int digit: digits){
            sum += Math.pow(digit, power);
        }
        return sum == Math.abs(number);
    }
    public static void findLargestAndSecondLargest(int[] digits){
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int digit : digits) {
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit > secondLargest && digit != largest) {
                secondLargest = digit;
            }
        }
        System.out.println("Largest" +largest);
        System.out.println("Second largest" + (secondLargest == Integer.MIN_VALUE ? "None" : secondLargest));
        }
        public static void findsmallestAndSecondSmallest(int[] digits){
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for(int digit : digits){
            if(digit < smallest){
                secondSmallest = smallest;
                smallest = digit;
            } else if(digit < secondSmallest && digit != smallest){
                secondSmallest = digit;
            }
        }
            System.out.println("Smallest" +smallest);

            System.out.println("Second smallest" +(secondSmallest == Integer.MAX_VALUE ? "None" :secondSmallest) );
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int input = sc.nextInt();
        int[] digitsArray = storeDigits(input);
        System.out.println("digit count" +isDuckNumber(digitsArray));
        System.out.println("Is armstrong number" +isArmstrongNumber(input));
        findLargestAndSecondLargest(digitsArray);
        findsmallestAndSecondSmallest(digitsArray);
    }
}
