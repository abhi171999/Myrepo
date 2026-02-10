//Private constructor
//Single instance throughout JVM
//Thread-safe using double-checked locking
//volatile prevents instruction reordering

package Interview;

public class Singleton {

    //private static instance
    private static volatile Singleton instance;

    //private constructor
    private Singleton(){}

    //public method to get instance
    public static Singleton getInstance(){
        if(instance == null){
            synchronized ((Singleton.class)){
                if(instance == null){
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
