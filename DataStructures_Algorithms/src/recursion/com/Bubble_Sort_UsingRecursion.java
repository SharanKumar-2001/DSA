package recursion.com;

import java.util.Arrays;

public class Bubble_Sort_UsingRecursion {

	public static void main(String[] args) {
		int[] arr = { 1, 3, 4, 2 };
		bubble(arr, arr.length-1, 0);      //here r=arr.length-1, c=column take as 0
		System.out.println(Arrays.toString(arr));
		
		
	}

	static void bubble(int[] arr, int r, int c) {             //here r=arr.length-1, c=column take as 0

		if (r == 0) {
			return;
		}

		if (c < r) {
			if (arr[c] > arr[c + 1]) {
				//swap
				int temp = arr[c];
				arr[c] = arr[c + 1];
				arr[c + 1] = temp;
			}
			bubble(arr, r, c + 1);
		} else {
			bubble(arr, r - 1, 0);
		}

	}

}
