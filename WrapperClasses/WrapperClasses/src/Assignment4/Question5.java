package Assignment4;

public class Question5 {
    public void wrapperClassUtilityMethods(){
        int a=Integer.parseInt("123");
        System.out.println(a);
       double b= Double.parseDouble("3.14");
        System.out.println(b);
       boolean c= Boolean.parseBoolean("true");
        System.out.println(c);
       String d= Integer.toBinaryString(10);
        System.out.println(d);
       boolean e= Character.isDigit('5');
        System.out.println(e);
        char f=Character.toUpperCase('a');
        System.out.println(f);
    }
    static void main(String[] args){
        Question5 q5=new Question5();
        q5.wrapperClassUtilityMethods();
    }
}
