package string;

import java.util.*;

public class StringPracticeQuestions {

    public static void main(String[] args){
       String s = "aabccd";
       String s1 = "silent";
       String s2 = "12345";
        String arr = "Hi I am Abhishek";

//       reverseString(s);
//       isPalindrome(s1);
//       countVowelsAndConsonants(s);
//        frequencyOfCharacter(s);
//        removeDuplicates(s);
//        firstNonRepeatingChar(s);
//        areAnagrams(s1,s2);
//        longestWord(arr);
//        onlyDigits(s2);
//        startAndEndWithSameCharacterSubstring(s);
//        containsAllUniqueCharacters(s);
//        longestSubstring(s);
        countNumberOfEachLetter(s);
    }

    public static void reverseString(String s){
        char[] ch = s.toCharArray();
        int start = 0;
        int end = ch.length - 1;
        String s1 = "";

        while(start < end){
            char temp = ch[start];
            ch[start] = ch[end];
            ch[end] = temp;
            start++;
            end--;
        }

        for(char ch1 : ch){
            s1 += ch1;
        }

        System.out.println("The reversed string is: " + s1);
    }

    public static void isPalindrome(String s){
        String s1 = s.toLowerCase();

        StringBuilder sb = new StringBuilder(s1);
        sb.reverse();

        if(sb.toString().equals(s1)){
            System.out.println("The given string is Palindrome");
        }else{
            System.out.println("The given string is not Palindrome");
        }
    }

    public static void countVowelsAndConsonants(String s){
        String s1 = s.toLowerCase();
        int vowels = 0;
        int consonants = 0;

        char[] ch = s1.toCharArray();

            for(char ch1 : ch) {
                if ("aeiou".indexOf(ch1) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
            }


        System.out.println("The total number of vowels: " + vowels);
        System.out.println("The total number of consonants: " + consonants);
    }

    public static void frequencyOfCharacter(String s){
        char[] ch = s.toCharArray();
        Map<Character,Integer> map = new HashMap<>();

        for(char ch1 : ch) {
            map.put(ch1, map.getOrDefault(ch1, 0) + 1);
        }

        for(Map.Entry<Character,Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static void removeDuplicates(String s){
        String s1 = s.toLowerCase();
        char[] ch = s1.toCharArray();

        Set<Character> set = new LinkedHashSet<>();

        for(char ch1 : ch){
            set.add(ch1);
        }

        StringBuilder sb = new StringBuilder();

        for(char ch2 : set){
            sb.append(ch2);
        }

        System.out.println(sb.toString());
    }

    public static void firstNonRepeatingChar(String s){
        String s1 = s.toLowerCase();
        char[] ch = s1.toCharArray();

        Map<Character,Integer> map = new HashMap<>();

        for(char ch1 : ch){
            map.put(ch1,map.getOrDefault(ch1,0) + 1);
        }

        for(Map.Entry<Character,Integer> entry : map.entrySet()){
            if(entry.getValue() == 1){
                System.out.println(entry.getKey());
                break;
            }
        }
    }

    public static void areAnagrams(String s1, String s2){
        String str1 = s1.toLowerCase();
        String str2 = s2.toLowerCase();

        char[] ch1 = str1.toCharArray();
        char[] ch2 = str2.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        if(Arrays.equals(ch1,ch2)){
            System.out.println("The given strings are anagrams");
        }else{
            System.out.println("The given strings are not anagrams");
        }

    }

    public static void longestWord(String s){
        String[] s1 = s.split(" ");
        String s2 = "";

        for(String str : s1){
            if(str.length() > s2.length()){
                s2 = str;
            }
        }

        System.out.println("The longest word is: " + s2);
    }

    public static void onlyDigits(String s){

        char[] ch = s.toCharArray();
        int count = 0;
        int length = s.length();

        for(char ch1 : ch){
            if(Character.isDigit(ch1)){
                count++;
            }
        }
        if(count == length){
            System.out.println("The string only contains digits");
        }else{
            System.out.println("The string does not contain only digits");
        }
    }

    public static void startAndEndWithSameCharacterSubstring(String s){
        String s1 = s.toLowerCase();
        int count = 0;

        for(int i = 0; i < s1.length(); i++){
            for(int j = i; j <s1.length(); j++){
                if(s1.charAt(i) == s1.charAt(j)){
                    count++;
                }
            }
        }

        System.out.println("The string starts with the same character substring: " + count);
    }

    public static void containsAllUniqueCharacters(String s){
        char[] ch = s.toCharArray();
        int count = 0;

        Map<Character, Integer> map = new HashMap<>();

        for(char ch1 : ch){
            map.put(ch1, map.getOrDefault(ch1, 0) + 1);
            }


        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            if(entry.getValue() > 1){
                count++;
            }
        }
        if(count > 1){
            System.out.println("The string does not only contains unique characters");
        }else{
            System.out.println("The string contains unique characters");
        }
    }

    public static void longestSubstring(String s){
        int maxLength = 0;
        String longest = "";

        for(int i = 0; i < s.length(); i++){
            Set<Character> set = new HashSet<>();
            StringBuilder sb = new StringBuilder();
            for(int j = i; j < s.length(); j++){
                char c = s.charAt(j);
                if(set.contains(c)){
                    break;
                }

                set.add(c);
                sb.append(c);
            }

            if(sb.length() > maxLength){
                maxLength = sb.length();
                longest = sb.toString();
            }
        }

        System.out.println("The longest substring is: " + longest);
    }

    public static void countNumberOfEachLetter(String s){

        StringBuilder sb = new StringBuilder();
        int count = 1;

        for(int i  = 1; i < s.length(); i++){
            if(s.charAt(i) == s.charAt(i - 1)){
                count++;
            }
            else{
                sb.append(s.charAt(i - 1)).append(count);
                count = 1;
            }
        }

        sb.append(s.charAt(s.length() - 1)).append(count);
        System.out.println(sb.toString());
    }


}
