package com.gla.level3;

import java.util.Scanner;

public class AdvancedNumberChecker {
    public static int countDigits(int number){
        return String.valueOf(Math.abs(number)).length();
    }
    public static int[] storeDigits(int number){
        int count = countDigits(number);
        int[] digits = new int[count];
        int temp = Math.abs(number);
        for(int i = count-1; i>=0; i--){
            digits[i] =temp % 10;
            temp /=10;
        }
        return digits;
    }
    public static int[] reverseArray(int[] digits){
        int[] reversed = new int[digits.length];
        for(int i =0; i<digits.length; i++){
            reversed[i] = digits[digits.length-1-i];
        }
        return reversed;
    }
    public static boolean compareArrays(int[] arr1, int[] arr2){
        if(arr1.length != arr2.length)
        {
            return false;
        }
        for(int i =0; i<arr1.length; i++){
            if(arr1[i] != arr2[i]){
                return false;
            }
        }
        return true;
    }
    public static boolean isPalindrome(int[] digits){
        int[] reversed = reverseArray(digits);
        return compareArrays(digits,reversed);
    }
    public static boolean isDuckNumber(int[] digits){
        for (int digit : digits){
            if(digit ==0){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int input = sc.nextInt();
        int[] digitsArray = storeDigits(input);
        int[] reversedArray = reverseArray(digitsArray);
        System.out.println("Original array" +java.util.Arrays.toString(digitsArray));
        System.out.println("Reversed arry" +java.util.Arrays.toString(reversedArray));
        System.out.println("IS Palindrome" +isPalindrome(digitsArray));
        System.out.println("IS duck number" +isDuckNumber(digitsArray));

    }

}
