package Quick_Placement_Preps;

import java.util.Arrays;

public class prep_1 {
    public static void String_Reversal(String str){
        char [] charArray = str.toCharArray();
        int start = 0;
        int end = str.length() - 1;
        while(start < end){
            char temp = charArray[start];
            charArray[start] = charArray[end];
            charArray[end] = temp;
            start++;
            end--;
        }
        System.out.println(charArray);
    }
    public static void Palindrome_Check(String str){
        char [] charArray = str.toCharArray();
        int start = 0;
        int end = str.length() - 1;
        boolean ispalindrome = true;
        while(start < end){
            if(charArray[start] == charArray[end]){
                start++;
                end--;
            }
            else{
                ispalindrome = false;
                break;
            }
        }
        if(ispalindrome){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
    public static void CharFrequency_Check(String str){
        char [] charArray = str.toCharArray();
        boolean [] visited = new boolean[charArray.length];

        for(int i = 0; i < charArray.length; i++){
            if(visited[i] == true){
                continue; // skip
            }
            int count = 1;
            for(int j = i+1; j < charArray.length; j++){
                if(charArray[i] == charArray[j]){
                    count++;
                    visited[j] = true;
                }
            }
            System.out.println(charArray[i] + " -----> " + count);
        }
    }
    public static void Finding_Duplicates(int [] arr){
        int [] arr2 = {};
        for(int i = 0; i < arr.length; i++){
            int count = 1;
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    count++;
                }
            }
            if(count > 1){
                System.out.println(arr[i]);
            }
        }
    }
    public static void removingduplicates(int[] arr) {
        for(int i =  0; i < arr.length; i++){
            boolean duplicate = false;
            for(int j = i+1 ; j < arr.length ; j++){
                if(arr[i] == arr[j]){
                    duplicate = true;
                    break;
                }
            }
            if(duplicate != true){
                System.out.print(arr[i]+ " ");
            }
        }
        System.out.println();
    }
    public static int [] TwoSum(int [] arr, int target){
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                sum =  arr[i] + arr[j];
                if(target == sum){
                    return new int []{i,j};
                }
            }
        }
        return null;
    }
    public static void linearsearch(int [] arr,int target){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                System.out.println("Element found at "+ i);
            }
        }
    }
    public static void binary_search(int [] arr,int target){
        int low = 0;
        int high = arr.length-1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(arr[mid] == target){
                System.out.println("Element found at "+ mid);
                return;
            }
            else if(arr[mid] < target){
                low = mid+1;
            }
            else if(arr[mid] > target){
                high = mid-1;
            }
        }
    }
    public static void Missing_Number(int [] arr){
        int n = arr.length;
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum = sum + arr[i];
        }
        int original_sum = n * (n+1) / 2;
        int element = original_sum - sum;
        System.out.println(element);
    }
    public static void Secondlargest_number(int [] arr){
         int n =  arr.length;
         int largest;
         int secondlargest;
         if(n == 1){
             return;
         }
         if(arr[0] > arr[1]){
             largest = arr[0];
             secondlargest = arr[1];
         }
         else{
             largest = arr[1];
             secondlargest = arr[0];
         }
         for(int i = 2; i < n; i++){
             if(arr[i] > largest){
                 secondlargest = largest;
                 largest = arr[i];
             }
             else if (arr[i] > secondlargest && arr[i] != largest){
                 secondlargest = arr[i];
             }
         }
        System.out.println(secondlargest);
    }
    public static void countnoofdigits(int n){
        int count = 0;
        while(n>0){
            count++;
            n = n/10;
        }
        System.out.println(count);
    }
    public static void armstrongnumber(int n){
        int original_n = n;
        int count = 0;
        int temp = n;

        while(temp>0){
            count++;
            temp = temp/10;
        }
        int amstrong = 0;

        temp = n;
        while(temp > 0){
            int remiander =  temp % 10;
            amstrong += (int) Math.pow(remiander, count);
            temp /= 10;
        }
        System.out.println(amstrong);
        if(amstrong == original_n){
            System.out.println("Armstrong number");
        }
        else{
            System.out.println("Not Armstrong number");
        }
    }
    public static void BubbleSort(int [] arr){
        int n = arr.length;
        for(int i = 0; i < n-1; i++){
            for(int j = 0; j < n-i-1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void SelectionSort(int [] arr){
        int n = arr.length;
        for(int i = 0 ; i < n-1 ; i++){
            int smallest = i;
            for(int j = i+1; j < n; j++){
                if(arr[j] < arr[smallest]){
                    smallest = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = temp;
        }
        System.out.println("The selection sort is: "+Arrays.toString(arr));
    }

    static void main() {
        String_Reversal("sailesh");
        Palindrome_Check("madam");
        CharFrequency_Check("madam");
        int [] arr = {10, 20, 30, 20, 40, 10, 50, 30};
        Finding_Duplicates(arr);
        removingduplicates(arr);
        int [] arr2 = {2, 1, 0, 15};
        System.out.println(Arrays.toString(TwoSum(arr2, 9)));
        linearsearch(arr2, 11);
        binary_search(arr2, 15);
        int[] arr3 = {0, 1, 2, 3, 4, 6, 7, 8, 9};
        Missing_Number(arr3);
        Secondlargest_number(arr3);
        countnoofdigits(1234);
        armstrongnumber(154);
        BubbleSort(arr2);
        SelectionSort(arr2);
    }
}
