package com.gla.level2;

import java.util.Scanner;

public class LengthOfString {
    public static int getLength(String text){
        int count =0;
        try{
            while(true){
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e){
            return count;
        }
    }
    public  static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string");
        String userInput = sc.next();
        int myLength = getLength(userInput);
        int javaLength = userInput.length();
        System.out.println("Length calculated by our logic " + myLength);
        System.out.println("Length calculated by " + javaLength);
    }
    }

