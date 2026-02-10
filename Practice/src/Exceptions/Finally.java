package Exceptions;

public class Finally {

    public static void main(String[] args) {
        System.out.println(divide(9,0));
    }

    public static int divide(int a, int b){
        try{
            return a / b;
        }catch(ArithmeticException e){
            return -1;
        }finally {
            System.out.println("Error");
        }
    }
}
