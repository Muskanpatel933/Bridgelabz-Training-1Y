package com.gla.level2;

public class PalindromeChecker {
    private String text;
    public PalindromeChecker(String text){
        this.text = text;
    }
    public boolean isPalindrome(){
        String cleanText = text.toLowerCase();
        int left =0;
        int right = cleanText.length()-1;
        while(left<right){
            if(cleanText.charAt(left) != cleanText.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public void displayResult() {
        System.out.println("Text" + text);
        if (isPalindrome()) {
            System.out.println("it is a palindrome");
        } else {
            System.out.println("It is not a palindrome");
        }
    }
        public static void main(String[] args){
            PalindromeChecker check1 = new PalindromeChecker("Madam");
            PalindromeChecker check2 = new PalindromeChecker("Java");
            check1.displayResult();
            check2.displayResult();

    }
}
