package com.gla.level1;

import java.util.Scanner;

public class CompareString {
    public static boolean compareStrings(String str1, String str2){
        if(str1.length() != str2.length()){
            return false;
        }
        for(int i=0; i<str1.length(); i++){
            if(str1.charAt(i) != str2.charAt(i)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the first string");
        String string1 =sc.next();
        System.out.println("Enter the second string");
        String string2=sc.next();
        boolean customResult = compareStrings(string1, string2);
        boolean builtInResult = string1.equals(string2);
        System.out.println("Comparison using charAt()" +customResult);
        System.out.println("Comparsion using equals" +builtInResult);
        if(customResult == builtInResult){
            System.out.println("Both methods returned the same result");
        }else{
            System.out.println("Result do not match");
        }
    }
}
