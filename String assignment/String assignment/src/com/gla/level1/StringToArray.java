package com.gla.level1;

import java.util.Arrays;
import java.util.Scanner;

public class StringToArray {
    public static char[] myToCharArray (String text){
        char[] result = new char[text.length()];
        for(int i=0; i<text.length(); i++){
            result[i] = text.charAt(i);
        }
        return result;
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a word" );
        String word =sc.next();
        char[] manualArray = myToCharArray(word);
        char[] javaArray = word.toCharArray();
        System.out.println("Manual array" + Arrays.toString(manualArray));
        System.out.println("java array" +Arrays.toString(javaArray));
        boolean isSame= Arrays.equals(manualArray, javaArray);
        System.out.println("Are both arrays same" +isSame);
    }
}
