
package com.gla.level1;


import java.util.Scanner;

public class OutOfBoundException {
    public static void generateException(String text) {
        System.out.println("Generating exception");
        char ch = text.charAt(50);
        System.out.println("this line never print");
    }
    public static void demonstrateHandleException(String text)
    {
        System.out.println("Handling Exception");
        try {
            char ch =text.charAt(50);
            System.out.println("Letter is" +ch);
        } catch
        (StringIndexOutOfBoundsException e){
            System.out.println("Error got catch");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word");
        String word = sc.next();
        demonstrateHandleException(word);
        System.out.println("Program successfully finish");
    }
}
