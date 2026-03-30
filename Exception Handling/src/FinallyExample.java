public class FinallyExample {
    public static void main(String[] args){
        try {
            int data =25/5;
            System.out.println("Result" +data);
        } catch (NullPointerException e){
            System.out.println("catch block");
        }finally {
            System.out.println("this always run");
        }
    }
}
