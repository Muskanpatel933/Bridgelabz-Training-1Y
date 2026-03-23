package com.gla.level1;

import jdk.jshell.SourceCodeAnalysis;

import java.util.Scanner;

public class NumberFormat {
    public static void generateException(String text) {
        System.out.println("Generating NumberFormatException");
        int num = Integer.parseInt(text);
        System.out.println("The number is" + num);
    }

    public static void handleException(String text) {
        System.out.println("Handling Exception ");
        try {
            int num = Integer.parseInt(text);
            System.out.println("Converted Number" + num);
        } catch (NumberFormatException e) {
            System.out.println("numberFormat occured");
            System.out.println("cannot convert this text into a number");
        } catch (RuntimeException e) {
            System.out.println("A generic runtimeexception occured");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter some text");
        String intputuser = sc.next();
        handleException(intputuser);
        System.out.println("Program finised");
    }
}


