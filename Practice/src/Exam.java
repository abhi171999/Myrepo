import java.util.*;
import java.util.stream.Collectors;

public class Exam {

    public static void main(String[] args){
        String s = "madam";
        int n = 7;
        int[] arr = {2,6,78,9,65,34,99};
        String s1 = "Java Spring Boot";
        List<String> list = List.of("java", "spring", "kafka", "java", "spring");
        List<Integer> list1 = List.of(35,24,10,9,78,9,1,9);
//        firstNonRepeatingCharacter(s);



    }

    public static void sortMap(Map<String, Integer> map){
        Map<String, Integer> result = map
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (oldValue, newValue) -> oldValue, LinkedHashMap::new
                ));
        System.out.println(result);
    }

}
