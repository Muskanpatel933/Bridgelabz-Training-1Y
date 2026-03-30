public class MultipleCatchDemo {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int result = a / b;
            System.out.println("Result" + result);
            int arr[] = new int[5];
            arr[10] = 50;
        } catch (ArithmeticException e) {
            System.out.println("Error task 1 is failed");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error task 2 failed");
        }
    }
}