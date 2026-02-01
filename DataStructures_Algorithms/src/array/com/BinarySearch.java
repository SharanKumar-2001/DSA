package array.com;

public class BinarySearch {

	public static void main(String[] args) {
		
		int a[] = { 1, 3, 5, 6, 7, 8, 11, 15 };
		int target = 5;

		int result = bs(a, target);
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

}
