package com.gla.level1;

import java.util.Scanner;

public class SubStringCompare {
    public static String createManualSubstring(String text, int start, int end) {
        String result = "";
        for (int i = start; i < end; i++) {
            result = result + text.charAt(i);
        }
        return result;
    }

    public static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a long word ");
        String word = sc.next();
        System.out.println("Enter start index ");
        int start = sc.nextInt();
        System.out.println("enter end index");
        int end = sc.nextInt();
        String sub1 = createManualSubstring(word, start, end);
        String sub2 = word.substring(start, end);
        boolean finalResult = compareStrings(sub1, sub2);
        System.out.println("manual result(charAt)" + sub1);
        System.out.println("java result (substring)" + sub2);
        System.out.println(" both match" + finalResult);
    }
}


