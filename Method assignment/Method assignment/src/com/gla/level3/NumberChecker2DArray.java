package com.gla.level3;

import java.util.Scanner;

public class NumberChecker2DArray {
    public static int countDigits(int number) {
        return String.valueOf(Math.abs(number)).length();
    }

    public static int[] storeDigit(int number) {
        int count = countDigits(number);
        int[] digits = new int[count];
        int temp = Math.abs(number);
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp /= 10;
        }
        return digits;
    }

    public static int findSumOfDigits(int[] digits) {
        int sum = 0;
        for (int digit : digits) {
            sum += digit;
        }
        return sum;
    }

    public static int findSumOfSquares(int[] digits) {
        int sum = 0;
        for (int digit : digits) {
            sum += Math.pow(digit, 2);
        }
        return sum;
    }

    public static boolean isHarshadNumber(int number) {
        int[] digits = storeDigit(number);
        int sum = findSumOfDigits(digits);
        return (number % sum == 0);
    }

    public static void findDigitFrequency(int number) {
        int[] digits = storeDigit(number);
        int[][] freq = new int[10][2];
        for (int i = 0; i < 10; i++) {
            freq[i][0] = i;
            freq[i][1] = 0;
        }
        for (int i = 0; i < 10; i++) {
            freq[i][0] = i;
            freq[i][1] = 0;
        }
        for (int digit : digits) {
            freq[digit][1]++;
        }
        System.out.println("Digit Frequency ");
        for (int i = 0; i < 10; i++) {
            if (freq[i][1] > 0) {
                System.out.println(" " + freq[i][0] + " " + freq[i][1]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int input = sc.nextInt();
        int[] digitsArray = storeDigit(input);
        System.out.println("Sum of digit" + findSumOfDigits(digitsArray));
        System.out.println("IS harshad number" + isHarshadNumber(input));
        System.out.println("Digit Frequency table");
        findDigitFrequency(input);
    }
}






