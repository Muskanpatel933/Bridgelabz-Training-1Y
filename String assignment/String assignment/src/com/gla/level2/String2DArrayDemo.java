package com.gla.level2;


import java.util.Scanner;

public class String2DArrayDemo {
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
    public static String[][] create2DArray(String[] words){
        String[][] data = new String[words.length][2];
        for(int i=0; i< words.length; i++){
            data[i][0] = words[i];
            int len = getLength(words[i]);
            data[i][1] = String.valueOf(len);
        }
        return data;
    }
    public static  void  main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a sentence");
        String input = sc.nextLine();
        String[] words = input.split(" ");
        String[][] table = create2DArray(words);
        for(int i = 0; i< table.length; i++) {
            int lengthVal = Integer.parseInt(table[i][1]);
            System.out.println(table[i][0] + lengthVal);
        }
    }
}
    
