package Assignment4;

import java.util.Scanner;

public class Question8 {
    public void characterWrapper(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string");
        String input = sc.nextLine();
        int letters =0;
        int digits=0;
        int specialChars =0;

        for(int i=0;i<input.length();i++){
            char ch=input.charAt(i);
            if(Character.isLetter(ch)){
                letters++;
            }else if(Character.isDigit(ch)){
                digits++;
            }else if (!Character.isWhitespace(ch)){
                specialChars++;
            }
        }
        System.out.println("Total letters    " +letters);
        System.out.println("Total digits  "+digits);
        System.out.println("Total special char  "+specialChars);
    }
    public static void main(String[] args){
        Question8 q8=new Question8();
        q8.characterWrapper();
    }
}
