package com.gla.level1;

public class ArrayIndex {
    public static void generateException(int[] numbers){
System.out.println("Generating Array");
int value = numbers[10];
System.out.println("Value at index 10" +value);
    }
    public static void handleException(int[] numbers){
        System.out.println("Handling Exception");
        try {
            int value = numbers[10];
            System.out.println("Value at index 10" + value);
        }
        catch(RuntimeException e) {
            System.out.println("A generic RuntimeException ");
        }
        }
        public static void main(String[] args){
        int[] myNumbers = {10,20,30,40,50};
    }
}
