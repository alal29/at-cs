import java.lang.*;
import java.util.Arrays;

public class BubbleSort {

public static void bubbleSort(int arr[])
    {
        int i, j, temp;
        boolean swapped;
        for (i = 0; i < arr.length - 1; i++) {
            swapped = false;
            for (j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                     
                    // Swap arr[j] and arr[j+1]
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
 
            // If no two elements were
            // swapped by inner loop, then break
            if (swapped == false)
                break;
        }
    }
public static void main (String args[]) {
    int[] arr = new int[500000];

    //System.out.println("original sort");
    for(int i =0; i<arr.length; i++) {
        arr[i] = i;
    }

    //InsertionSort.insertionSort(arr);
    System.out.println(Arrays.toString(arr));


    System.out.println("before bubble sort");
    System.out.println(System.currentTimeMillis());

    bubbleSort(arr);

    System.out.println(System.currentTimeMillis());
    System.out.println("\n\nafter bubble sort");

}

}