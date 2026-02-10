package Streams;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamPractice {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        List<Integer> list2 = List.of(2,1,6,4,9,7);
        List<String> list1 = List.of("java", "spring", "docker");
//        test(list);
//        test2(list);
//        test3(list);
//        test4(list);
//        level2Test1(list);
//        level2Test2(list1);
//        level2Test3(list);
//        List<Integer> evenNumbers = level3Test1(list);
//        long count = level3Test3(list);
//        List<Integer> oddSquare = level3Test4(list);
//        System.out.println(evenNumbers);
//        System.out.println(count);
//        System.out.println(oddSquare);
//        int sum = level4Test1(list);
//        int max = level4Test2(list);
//        int product = level4Test3(list);
//        int squareEven = level4Test4(list);
//        int min = level4Test5(list);
//        System.out.println(sum);
//        System.out.println(max);
//        System.out.println(product);
//        System.out.println(squareEven);
//        System.out.println(min);
//        List<Integer> ascendingList = level5Test1(list2);
//        List<Integer> descendingList = level5Test2(list2);
//        int secondLargest = level5Test5(list2);
//        System.out.println(ascendingList);
//        System.out.println(descendingList);
//        System.out.println(secondLargest);
        boolean evenFind = level6Test1(list);
        System.out.println(evenFind);
    }

    public static void test(List<Integer> list){
        list.stream()
                .forEach(System.out::println);
    }

    public static void test2(List<Integer> list){
        list.stream()
                .filter(n -> n % 2 != 0)
                .forEach(System.out::println);
    }

    public static void test3(List<Integer> list){
        list.stream()
                .filter(n -> n > 10)
                .forEach(System.out::println);
    }

    public static void test4(List<Integer> list){
        list.stream()
                .filter(n -> n % 3 == 0 && n > 5)
                .forEach(System.out::println);
    }

    public static void level2Test1(List<Integer> list){
        list.stream()
                .map(n -> n * n)
                .forEach(System.out::println);
    }

    public static void level2Test2(List<String> list2){
        list2.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }

    public static void level2Test3(List<Integer> list){
        list.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .forEach(System.out::println);
    }

    public static List<Integer> level3Test1(List<Integer> list){
        List<Integer> evenNumbers = list.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        return evenNumbers;
    }

    public static String level3Test2(List<String> list){
        String s = list.stream()
                .collect(Collectors.joining(","));
        return s;
    }

    public static long level3Test3(List<Integer> list){
        return list.stream()
                .filter(n -> n > 5)
                .count();
    }

    public static List<Integer> level3Test4(List<Integer> list){
        return list.stream()
                .filter(n -> n % 2 != 0)
                .map(n -> n * n)
                .collect(Collectors.toList());
    }

    public static int level4Test1(List<Integer> list) {
        return list.stream()
                .reduce(0, Integer::sum);
    }

    public static int level4Test2(List<Integer> list) {
        return list.stream()
                .reduce(0,Integer::max);
    }

    public static int level4Test3(List<Integer> list){
        Optional<Integer> product = list.stream()
                .reduce((a,b) -> a * b);
        return product.orElse(0);
    }

    public static int level4Test4(List<Integer> list){
        return list.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .reduce(0, Integer::sum);
    }

    public static int level4Test5(List<Integer> list){
        return list.stream()
                .reduce(Integer::min)
                .orElseThrow(() -> new IllegalArgumentException("Empty list"));
    }

    public static List<Integer> level5Test1(List<Integer> list){
        return list.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    public static List<Integer> level5Test2(List<Integer> list){
        return list.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
    }

    public static List<Integer> level5Test3(List<Integer> list){
        return list.stream()
                .distinct()
                .collect(Collectors.toList());
    }

    public static List<String> level5Test4(List<String> list){
        return list.stream()
                .sorted(Comparator.comparing(String::length))
                .collect(Collectors.toList());
    }

    public static int level5Test5(List<Integer> list){
        return list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No second highest"));
    }

    public static boolean level6Test1(List<Integer> list){
        return list.stream()
                .anyMatch(n -> n % 2 == 0);
    }

    public static boolean level6Test2(List<Integer> list){
        return list.stream()
                .allMatch(n -> n >= 0);
    }

    public static boolean level6Test3(List<Integer> list){
        return list.stream()
                .noneMatch(n -> n > 100);
    }

    public static boolean level6Test4(List<String> list){
        return list.stream()
                .anyMatch(n -> n.startsWith("A"));
    }

    public static Optional<Integer> level7Test1(List<Integer> list){
        return list.stream()
                .filter(n -> n % 2 == 0)
                .findFirst();
    }

    public static Optional<Integer> level7Test2(List<Integer> list){
        return list.stream()
                .filter(n -> n > 50)
                .findAny();
    }

    public static Optional<String> level7Test3(List<String> list){
        return list.stream()
                .filter(n -> n.length() > 5)
                .findFirst();
    }

    public static Optional<Integer> level7Test4(List<Integer> list){
        return list.parallelStream()
                .filter(n -> n % 2 == 0)
                .findAny();
    }

    public static List<Integer> level8Test1(List<List<Integer>> list){
        return list.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public static long level8Test2(List<List<Integer>> list){
        return list.stream()
                .flatMap(List::stream)
                .count();
    }

    public static List<Integer> level8Test3(List<List<Integer>> list){
        return list.stream()
                .flatMap(List::stream)
                .distinct()
                .collect(Collectors.toList());
    }

    public static List<Integer> level8Test4(List<List<Integer>> list){
        return list.stream()
                .flatMap(List::stream)
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toList());
    }
    // for char and string using stream
    public static String q6(String input){
        return input.chars()
                .mapToObj(c -> (char) c)
                .distinct()
                .map(String::valueOf)
                .collect(Collectors.joining());
    }

    public static List<Integer> q7(List<List<Integer>> list){
        return list.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public static long q8(List<String> sentences){
        return sentences.stream()
                .flatMap(s -> Arrays.stream(s.split(" ")))
                .count();
    }

    public static Set<String> q9(List<String> sentences){
        return sentences.stream()
                .flatMap(s -> Arrays.stream(s.split(" ")))
                .collect(Collectors.toSet());
    }

    public static Map<Character, Long> q13(String input){
        return input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c,
                        Collectors.counting()
                ));
    }

    public static boolean q14(List<Integer> list){
        return list.stream()
                .allMatch(n -> n >= 0);
    }

    public static Optional<Character> q15(String input){

        Map<Character, Long> freqMap =
                input.chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(
                                c -> c,
                                Collectors.counting()
                        ));

        return freqMap.entrySet()
                .stream()
                .filter(n -> n.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst();
    }

    public static int p1(List<Integer> list){
        return list.stream()
                .filter(n -> n % 2 != 0)
                .map(n -> n * n)
                .reduce(0,Integer::sum);
    }

    public static List<String> p2(List<String> list){
        return list.stream()
                .map(String::toLowerCase)
                .sorted()
                .collect(Collectors.toList());
    }

    public static long p3(List<Integer> list){
        return list.stream()
                .filter(n -> n % 3  ==0 && n % 5 == 0)
                .count();
                
    }

    public static Optional<String> p4(List<String> list){
        return list.stream()
                .max(Comparator.comparing(String::length));
    }

    public static double p5(List<Integer> list){
        return list.stream()
                .collect(Collectors.averagingInt(Integer::intValue));
    }

    public static String p6(String sentence){
        return Arrays.stream(sentence.split(" "))
                .distinct()
                .collect(Collectors.joining(" "));
    }

}
