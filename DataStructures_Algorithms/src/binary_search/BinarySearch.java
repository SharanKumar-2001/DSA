package binary_search;

public class BinarySearch {

	public static void main(String[] args) {

		int[] a = { 1, 3, 5, 6, 7, 8, 11, 15 }; // Sorted array in Ascending order
		int target = 5;
		// int result = bs(a, target);
		check(a);

		int[] b = { 90, 75, 12, 10, 9, 6, 2, 1 }; // sorted in descending order
		int target1 = 75;
		int result = bs_des(b, target1);
		check(b);

		if (result != -1) {
			System.out.println("Element found at index of: " + result);
		} else {
			System.out.println("Element not found in the array");
		}

	}

	public static int bs(int[] a, int target) {
		int loopcount = 0;
		int left = 0;
		int right = a.length - 1;

		while (left <= right) {
			loopcount++;
			int mid = (left + right) / 2;

			if (a[mid] == target) {
				System.out.println("Loopcount is : " + loopcount);
				return mid;
			} else if (a[mid] < target) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}

		}

		return -1;
	}

	static int bs_des(int[] b, int target) {
		int start = 0;
		int end = b.length - 1;

		while (start < end) {

			int mid = start + (end - start) / 2;

			if (b[mid] == target) {
				return mid;
			} else if (b[mid] < target) {
				end = mid - 1;
			} else {
				start = mid + 1;
			}
		}

		return -1;
	}

	// How to check or find the array is sorted in ascending order or descending
	// order
	static void check(int[] a) { // boolean isASC= a[start]<a[end]

		if (a[0] < a[a.length - 1]) {
			System.out.println("it is Ascending order");
		} else {
			System.out.println("It is descending order");
		}

	}
}
