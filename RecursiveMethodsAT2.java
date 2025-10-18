
public class RecursiveMethodsAT2 {

    // 1. factorial
    public static long factorial(int y){
        if (y<=1) return 1;
        return y * factorial(y-1);
    }

    // 2. power: x^n
    public static long power(long x, int n){
        if (n==0) return 1;
        if (n<0) return 0; // not handling negative exponents here
        long half = power(x, n/2);
        if (n%2==0) return half*half;
        return x*half*half;
    }

    // 3. sum of array
    public static int arraySum(int[] arr){
        return arraySumHelper(arr, 0);
    }
    private static int arraySumHelper(int[] arr, int idx){
        if (idx>=arr.length) return 0;
        return arr[idx] + arraySumHelper(arr, idx+1);
    }

    // 4. find max in array
    public static int findMax(int[] arr){
        return findMaxHelper(arr, 0, Integer.MIN_VALUE);
    }
    private static int findMaxHelper(int[] arr, int idx, int curMax){
        if (idx>=arr.length) return curMax;
        return findMaxHelper(arr, idx+1, Math.max(curMax, arr[idx]));
    }

    // 5. count occurrences of a target in array
    public static int countOcc(int[] arr, int target){
        return countOccHelper(arr, 0, target);
    }
    private static int countOccHelper(int[] arr, int idx, int target){
        if (idx>=arr.length) return 0;
        return (arr[idx]==target?1:0) + countOccHelper(arr, idx+1, target);
    }

    // Generic recursive reverse of a string
    public static String reverseString(String s){
        if (s==null || s.length()<=1) return s;
        return s.charAt(s.length()-1) + reverseString(s.substring(0,s.length()-1));
    }
}
