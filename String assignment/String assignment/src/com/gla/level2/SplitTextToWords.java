package com.gla.level2;

import java.util.Scanner;

public class SplitTextToWords {
    public static  int getLength(String text){
        int count = 0;
        try{
            while (true){
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e){
            return count;
        }
    }
    public static String[]
    splitWords(String text){
        int len = getLength(text);
        int spaces =0;
        for(int i=0; i<len; i++){
            if(text.charAt(i) == ' ')
                spaces++;
        }
        String[] words = new String[spaces +1];
        int wordCount =0;
        int start =0;
        for(int i=0; i<len; i++){
            if(text.charAt(i) == ' '){
                words[wordCount++] = text.substring(start, i);
                start = i+1;
            }
        }
        words[wordCount ]= text.substring(start , len);
        return words;
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a sentence");
        String userInput = sc.nextLine();
        String[] myWords = splitWords(userInput);
        String[] javaWords = userInput.split(" ");
        System.out.println("Words found using custom logic");
        for(String w: myWords){
            System.out.println("" + w);
        }
    }
}
