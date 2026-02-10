package Exceptions;

public class try_catch {

    public static void main(String[] args){
        int a = 9;
        int b = 0;

        divide(a,b);
        System.out.println("Good Job");
    }

    public static int divide(int a, int b){
        try {
            return a / b;
        } catch(ArithmeticException e) {
            System.out.println("Division by zero");
            return 0;
        }
    }
}
