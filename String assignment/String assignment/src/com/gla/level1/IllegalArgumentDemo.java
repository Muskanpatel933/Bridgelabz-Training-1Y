package com.gla.level1;

import java.util.Scanner;

public class IllegalArgumentDemo {
    public static void generateException(String text) {
        System.out.println("Method crash");
        String result = text.substring(10, 5);
        System.out.println(result);
    }
    public static void handleException(String text){
        System.out.println("Method try to catch");
        try{
            String result = text.substring(10, 5);
            System.out.println(result);}
        catch(IllegalArgumentException e){
            System.out.println(" caught ");
        }
        catch(RuntimeException e){
            System.out.println("Caught");
        }
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a word");
        String word = sc.next();
        handleException(word);
        System.out.println("Program completed");
    }
}
