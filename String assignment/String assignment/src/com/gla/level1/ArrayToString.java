package com.gla.level1;

public class ArrayToString {
    public static String myToString(char[] arr){
        String result="";
        for(int i=0; i<arr.length; i++) {
            result = result + arr[i];
        }
            return result;
        }
        public static void main(String[] args){
        char[] myChars= {'H' , 'e' , 'l' , 'l' , 'o'};
        String manualStr = myToString(myChars);
        String javaStr= String.valueOf(myChars);
        System.out.println("Manual word " +manualStr);
        System.out.println(" java word" +javaStr);
        boolean match = manualStr.equals(javaStr);
        System.out.println("Do they match" +match);
    }

}
