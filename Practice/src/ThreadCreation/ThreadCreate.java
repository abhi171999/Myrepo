package ThreadCreation;

public class ThreadCreate {

    public static void main(String[] args) {
        Thread thread1 = new Thread1("thread1");
        System.out.println( Thread1.currentThread().getName() +" started");
        thread1.start();
        System.out.println( Thread1.currentThread().getName() + " exited");
    }
}
