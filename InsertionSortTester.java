
//insertion sort tester 

import static java.lang.System.*;
import java.util.Arrays;

public class InsertionSortTester
{
   public static void main( String args[] )
   {
		int[] array = {39,6,11,23,18,3,20,5,57,15};

		int[] inc = new int[500000];
		for(int i = 0; i<inc.length; i++) {
			inc[i] = i;
		}
		
		int[] ran = new int[1000];
		for(int b = 0; b<ran.length; b++) {
			ran[b] = (int)(Math.random()*1000);;
		}
		
		int[] dec = new int[500000];
		int smaller =0;
		for(int d = dec.length-1; d>0; d--) {
			dec[smaller++] = d;
		}

		
		out.println("before insertion sort");
//		out.println(Arrays.toString(array));
		System.out.println(System.currentTimeMillis());

		InsertionSort.insertionSort(inc);
		System.out.println(System.currentTimeMillis());

//		out.println("\n\nafter insertion sort");
//		out.println(Arrays.toString(array));
	}
}