package com.gla.level1;

import java.util.Scanner;

public class CompareTwoString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first word");
        String str1 = sc.next();
        System.out.println("Enter second word ");
        String str2 = sc.next();
        boolean areSame = true;
        if(str1.length() != str2.length()) {
            areSame = false;
        } else{
            for (int i=0; i<str1.length();i++){
                if(str1.charAt(i) != str2.charAt(i)){
                    areSame = false;
                    break;
                }
            }
        }
        boolean builtInResult = str1.equals(str2);
        System.out.println("Two String are same (charAt)" +areSame);
        System.out.println(" result using  (equal)" + builtInResult);

    }
}
