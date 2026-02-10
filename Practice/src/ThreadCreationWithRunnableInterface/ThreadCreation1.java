package ThreadCreationWithRunnableInterface;
//We use runnable interface because if we extend Thread class what if we want to extend another class, and java
// does not support multiple inheritance, but implementing multiple interfaces is allowed.
public class ThreadCreation1{

    public static void main(String[] args) {
        Thread thread2 = new Thread(() -> {
            for(int i = 0; i < 5; i++){
                System.out.println(Thread.currentThread().getName() + " started in position " + i);
            }
        },
                "thread2");
        thread2.start();
    }
}
