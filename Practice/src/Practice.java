import java.util.*;

public class Practice {

    public static void main(String[] args){
        int d = 250;
        int[] arr1 = {10,99,56,78,98,56};
        String s = "Java is Awesome";
      List<Integer> list = new ArrayList<>();
      list.add(90);
      list.add(85);
      list.add(75);
      list.add(60);
      list.add(120);
      list.add(150);
      list.add(125);

      String[] arr = {"eat","tea","tan","ate","nat","bat"};
      int[] arr2 = { 1,2,3,4,6,7};
      int k = 3;

//      highestDuration(list,d);
//      pairAnagrams(arr);
//        largestNumber(arr1);
//        sumAndAverage(arr1);
//        countEvenAndOdd(arr1);
//        reverseArray(arr1);
//        targetElement(arr1);
//        copyElements(arr1);
//        findIndex(arr1);
//        secondLargest(arr1);
//        removeDuplicates(arr1);
//        sortedArray(arr1);
//        missingNumber(arr2);
//        rotateArray(arr2, k);
//        longestSubString(s);
//        countNumberOfLetters(s);
        ascendingOrder(s);

        System.out.print("Rotated array");
        for(int num : arr2 ){
            System.out.print(num + " ");
        }
    }


//    You are on a plane and you can watch two movies during this flight. You are given
//    List<Integer> movieDurations which includes all the movie durations. Y
//    ou are also given duration of the flight which is in d minutes. Now, you need to pick two movies
//    and the total duration of two movies is less than or equal to (d - 30min). Find the pair of movies
//    with the longest total duration and return their indexes. If multiple found, return the pair with longest movie.
//        Example1: Input: movieDurations = [90, 85, 75, 60, 120, 150, 125], d = 250 Output: [0, 6]
//    Explaination: movieDuration[0] + movieDuration[6] = 90 + 125 = 215 is the maximum number within 220 (250 min - 30 min).



    public static void highestDuration(List<Integer> list, int duration){
        int d = duration - 30;
        int closest = 0;
        int firstIndex= 0;
        int secondIndex = 0;

        for(int i = 0; i < list.size(); i++){
            for(int j = 0; j < list.size(); j++){
                if(list.get(i) + list.get(j) <= d && list.get(i) + list.get(j) > closest){
                    closest = list.get(i) + list.get(j);
                    firstIndex = i;
                    secondIndex = j;
                }

            }
        }
        System.out.print(List.of(firstIndex,secondIndex));
    }

//    Given an array of strings strs, group the anagrams together. You can return the answer in any order.
//    An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase, typically using a
//    ll the original letters exactly once.
//    Input: strs = ["eat","tea","tan","ate","nat","bat"]
//    Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
//    Input: strs = [""] Output: [[""]]

    public static void pairAnagrams(String[] arr){
        List<List<String>> list = new ArrayList<>();
        if(arr.length == 0){
            return;
        }

        Map<String, List<String>> map = new HashMap<>();
        for(String s : arr){
            char[] ch = s.toCharArray();
            Arrays.sort(ch);
            String key = new String(ch);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        list.addAll(map.values());
        System.out.println(list);
    }

    public static void largestNumber(int[] arr){
        int largest = 0;
        for(int i : arr){
            if(i > largest){
                largest = i;
            }
        }

        System.out.println("The largest number is: " + largest);
    }

    public static void sumAndAverage(int[] arr){
        int sum  = 0;
        for(int i : arr){
            sum += i;
        }

        double avg = (double) sum /2;
        System.out.println("The sum is: " + sum);
        System.out.println("The average is: " + avg);
    }

    public static void countEvenAndOdd(int[] arr) {
        int countEven = 0;
        int countOdd = 0;
        for(int i : arr){
            if(i % 2  == 0){
                countEven++;
            }else{
                countOdd++;
            }
        }
        System.out.println("THe count of even numbers is: " + countEven);
        System.out.println("The count of odd numbers is: " + countOdd);
    }

    public static void reverseArray(int[] arr){
        int start = 0;
        int end = arr.length - 1;
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println("The reversed array is: " + Arrays.toString(arr));
    }

    public static void targetElement(int[] arr){
        int target = 99;
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target) {
                count++;
            }
        }
        if(count > 0){
            System.out.println(("The array contains target element"));
        }else{
            System.out.println(("The array does not contain target element"));
        }
    }

    public static void copyElements(int[] arr){
        int[] arr1 = new int[arr.length];
        for(int i = 0; i < arr.length; i++){
            arr1[i] = arr[i];
        }
        System.out.println("The copy array is: " + Arrays.toString(arr1));
    }

    public static void findIndex(int[] arr){
        int target = 99;
        int index = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                index = i;
            }
        }
        System.out.println("The index of the given element is:" + index);
    }

    public static void secondLargest(int[] arr){
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i : arr){
            if(i > largest){
                secondLargest = largest;
                largest = i;
            }
            else if(i > secondLargest && i != largest){
                secondLargest = i;
            }
        }
        System.out.println("The second largest number in given array is: " + secondLargest);
    }

    public static void removeDuplicates(int[] arr){
        Set<Integer> set = new LinkedHashSet<>();

        for(int i : arr){
            set.add(i);
        }

        System.out.print("After removing duplicates:" + set);
    }

    public static void sortedArray(int[] arr){
        int n = arr.length;

        for(int i = 0; i < n - 1; i++){
            for(int j = 0; j < n - i - 1; j++){
                if(arr[j] > arr[j + 1]) {
                    int temp = arr[j];

                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.print("Sorted array: ");
        for(int num : arr){
            System.out.print(num + " ");
        }
    }

    public static void missingNumber(int[] arr){
        int n = arr.length + 1;
        int totalSum = n * (n + 1) / 2;
        int actualSum = 0;

        for(int i : arr){
            actualSum += i;
        }

        int missingNumber = totalSum - actualSum;
        System.out.println("The missing number is: " + missingNumber);

    }

    public static void reverse(int[] arr, int start, int end){

            while(start < end){
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;
                start++;
                end--;
            }
    }

    public static void rotateArray(int[] arr, int k){
        int n = arr.length;
        k = k % n;

        reverse(arr, 0, n - 1);
        reverse(arr,0 , k - 1);
        reverse(arr, k , n - 1);
    }

    public static void longestSubString(String s){

        int maxLength = 0;
        String longest = "";

        for(int i = 0; i < s.length(); i++){
            Set<Character> set = new HashSet<>();
            StringBuilder sb = new StringBuilder();;

            for(int j = i ; j < s.length(); j++){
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

    public static void countNumberOfLetters(String s){
        StringBuilder sb = new StringBuilder();
        int count = 1;

        for(int i = 1; i < s.length(); i++){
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

    public static void ascendingOrder(String s){
        String s1 = "";

        String[] str = s.split(" ");

        Arrays.sort(str,Comparator.comparing(String::length));
        s1 = String.join(" ",str);
        System.out.println(s1);
    }


}
