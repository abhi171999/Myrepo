import java.util.*;

public class Test {

    public static void main(String[] args) {
        int[] arr = {3, 2, 2, 3};
        int[] arr2 = {0, 9, 2, 3, 8};
        String[] s = {"bella", "label", "roller"};
        char[] ch = {'h', 'e', 'l', 'l', 'o'};
        String s1 = "listen";
        String s2 = "silens";
        int n = 121;

        exam(s1,s2);


    }

    public static void exam(String s1, String s2) {
        char[] ch1 = s1.toCharArray();
        char[] ch2 = s2.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        if(Arrays.equals(ch1, ch2)){
            System.out.println("Are anagrams");
        }else{
            System.out.println("Not anagrams");
        }
    }
}
