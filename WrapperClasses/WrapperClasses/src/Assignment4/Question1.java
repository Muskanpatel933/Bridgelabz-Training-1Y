package Assignment4;

import java.util.Scanner;

public class Question1 {
    public void primitiveToWapper()
    {
        Scanner sc= new Scanner(System.in);
        int num1=sc.nextInt();

        Integer num2=num1;

        System.out.println("Primitive data Type:  " +num1);
        System.out.println("Object data Type:  " +num2);
    }
    public static void main(){
        Question1 q1=new Question1();
        q1.primitiveToWapper();
    }
}
