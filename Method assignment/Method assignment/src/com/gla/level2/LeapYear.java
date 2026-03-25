package com.gla.level2;

import java.sql.SQLOutput;
import java.util.Scanner;

public class LeapYear {
    public static boolean isLeapYear(int year) {
        if (year < 1582) {
            return false;
        }
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            return true;
        } else {
            return false;
        }
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the year");
        int year = sc.nextInt();
        if(year<1582){
            System.out.println("This is not leap year");
        } else{
            if(isLeapYear(year)){
                System.out.println(year + "is not a leap year");
            }
        }
    }
}
