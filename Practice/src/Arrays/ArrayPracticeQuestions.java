package Arrays;

import java.util.*;

public class ArrayPracticeQuestions {

    public static void main(String[] args){
        int[] arr = {1,20,31,4,5,4};
        int k = 3;
        int num = 704;
//       largestNumber(arr);
//       sumAndAverage(arr);
//       countEvenAndOdd(arr);
//        reverseArray(arr);
//        targetElement(arr);
//        copyElements(arr);
//        findIndex(arr);
//        secondLargest(arr);
//        removeDuplicates(arr);
//        sortedArray(arr);
//        missingNumber(arr);

//        rotateArray(arr, k);
        convertToTitle(num);

//        System.out.print("Rotated Array ");
//        for(int num : arr){
//            System.out.print(num + " ");
//        }
    }

    public static void largestNumber(int [] arr){
       int largest = arr[0];
       for(int i = 0; i < arr.length; i++){
           if(arr[i] > largest){
               largest = arr[i];
           }
       }

       System.out.println("The largest number is " + largest);

    }

    public static void sumAndAverage(int[] arr){
        int sum = 0;
        int len = arr.length;
        for(int i = 0; i < arr.length; i++){
            sum = sum + arr[i];
        }

        double avg = sum / len;

        System.out.println("The sum is: " + sum);
        System.out.println("The average is: " + avg);
    }

    public static void countEvenAndOdd(int[] arr){
        int even = 0;
        int odd = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 2 == 0){
                even++;
            }else{
                odd++;
            }
        }

        System.out.println("The count of even numbers is: " + even);
        System.out.println("The count of odd numbers is: " + odd);
    }

    public static void reverseArray(int[] arr){
        int[] arr1 = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            arr1[i] = arr[arr.length - 1 - i];
        }

        System.out.println(Arrays.toString(arr1));
    }

    public static void targetElement(int[] arr){
        int target = 3;
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                count++;
            }
        }
        if(count > 0){
            System.out.println("Array contains specific element");
        }else{
            System.out.println("Array does not contain specific element");
        }
    }

    public static void copyElements(int[] arr){
        int[] arr1 = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            arr1[i] = arr[i];
        }
        System.out.println(Arrays.toString(arr1));
    }

    public static void findIndex(int[] arr){
        int target = 3;
        int index = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                index = i;
            }
        }

        System.out.println("The index of given element is:" + index);
    }

    public static void secondLargest(int[] arr){
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int num : arr){
            if( num > largest){
                secondLargest = largest;
                largest = num;
            }
            else if(num > secondLargest && num != largest){
                secondLargest = num;
            }
        }

        System.out.println("The second largest number is: " + secondLargest);
    }

    public static void removeDuplicates(int[] arr){
        Set<Integer> set = new LinkedHashSet<>();

        for(int i : arr){
            set.add(i);
        }

        for(int num : set){
            System.out.println(num);
        }
    }

    public static void sortArray(int[] arr){

        int smallest = Integer.MIN_VALUE;
        int[] arr1 = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            if(arr[i] < smallest){
                smallest = arr[i];
            }
            arr1[i] = arr1[i] + smallest;
        }
    }

    public static void sortedArray(int[] arr){
        int n = arr.length;

        for(int i = 0; i < n - 1; i++){
            for(int j = 0; j < n - i - 1; j++){
                if(arr[j] > arr[j + 1]){
                    int temp = arr[j];

                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.print("Sorted array ");
        for(int num : arr){
            System.out.print(num + " ");
        }
    }

    public static void missingNumber(int[] arr){
        int n = arr.length + 1;
        int totalSum = n * (n + 1)/2;
        int actualSum = 0;

        for(int i : arr){
            actualSum = actualSum + i;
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

        //Reverse the entire array
        reverse(arr, 0 , n - 1);

        //Reverse the first k elements
        reverse(arr, 0, k - 1);

        //Reverse the remaining elements
        reverse(arr, k, n -1);
    }

    public static void convertToTitle(int columnNumber) {
       char ch = 'A';
       System.out.println(ch);
       }

    }





