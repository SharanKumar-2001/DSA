package binary_search;

public class Infinite_Array {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20 };  //we take here infinite array
		int target = 5;

		System.out.println(findRange(arr, target));

	}

	static int findRange(int[] arr, int target) {
		int start = 0;
		int end = 1;

		while (target > arr[end]) {
			int temp = end + 1; // new start piont

			// double the box size
			// end = previousEnd+size of the box

			end = end + (end - start + 1) * 2;
			start = temp;

		}

		return binarysearch(arr, target, start, end);
	}

	static int binarysearch(int[] arr, int target, int start, int end) {

		while (start <= end) {
			int mid = (start + end) / 2;

			if (target < arr[mid]) {
				end = mid - 1;
			} else if (target > arr[mid]) {
				start = mid + 1;
			} else {
				return mid;
			}
		}

		return -1;

	}

}
