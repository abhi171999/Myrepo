//Key Points:
//Only one abstract method
//Can have default & static methods
//Used heavily in Streams & Lambda
//Notes
//Interface abstract methods cannot have a body

package Interview;

@java.lang.FunctionalInterface
public interface FunctionalInterface {

    int add(int a, int b);//abstract method

    default void print(){
        System.out.println("calculator interface");
    }

    public class Test {

        public static void main(String[] args) {
            FunctionalInterface calculator = (a, b) -> a + b;
            System.out.println(calculator.add(10,20));
        }
    }
}
