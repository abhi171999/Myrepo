package Exceptions;

public class CustomExceptions {

    public static void main(String[] args) {

        BankAccount bankAccount = new BankAccount(10);

        try{
             bankAccount.withdraw(500);
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
