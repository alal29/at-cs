import java.util.Arrays;

public class QuadraticSort {

	public static void maxSort(int[] arr) {
		for (int i = arr.length - 1; i > 0; i--) {
			int max = i;
			for (int in = i - 1; in >= 0; in--) {
				if (arr[in] > arr[max]) {
					max = in;
				}
			}
			if (max != i) {
				int temp = arr[i];
				arr[i] = arr[max];
				arr[max] = temp;
			}
		}
	}   

	public static void main(String[] args) {

		int[] array = { 39, 6, 11, 23, 18, 3, 20, 5, 57, 15 };

		System.out.println(Arrays.toString(array));
		maxSort(array);
		System.out.println(Arrays.toString(array));
	}

}
