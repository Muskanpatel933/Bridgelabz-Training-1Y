package com.gla.level3;

import java.util.Scanner;

public class UniqueCharacters {
   public static int getLength(String text){
       int count =0;
       for(char c:text.toCharArray()){
           count++;
       }
       return count;
    }
    public static char[] findUniqueChar(String text){
       int len = getLength(text);
       char[] tempArray = new char[len];
       int uniqueCount =0;
       for(int i=0; i<len; i++){
           char currentChar = text.charAt(i);
           boolean isRepeated = false;
           for(int j=0; j<len; j++){
               if(i != j&& currentChar == text.charAt(j)){
                   isRepeated = true;
                   break;
               }
           }
           if(!isRepeated){
               tempArray[uniqueCount++] =currentChar;
           }
       }
       char[] finalUnique = new char[uniqueCount];
       for(int i=0; i<uniqueCount; i++){
           finalUnique[i] = tempArray[i];
       }
       return finalUnique;

    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enterr a string");
        String text = sc.nextLine();
        char[] uniqueChar = findUniqueChar(text);
        for(char c: uniqueChar){
            System.out.println(c+ "");
        }
    }

}
