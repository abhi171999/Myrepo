package ThreadCreation;

public class ThreadLifecycle extends Thread{

    @Override
    public void run(){
        try{
            System.out.println("Thread is waiting for a fixed time");
            Thread.sleep(1000);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        ThreadLifecycle t = new ThreadLifecycle();
        t.start();;
        t.join();
        System.out.println("Thread has completed execution");
    }
}
