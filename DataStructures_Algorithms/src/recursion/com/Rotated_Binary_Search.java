package recursion.com;

public class Rotated_Binary_Search {
	public static void main(String[] args) {
		int[] arr = { 5, 6, 7, 8, 9, 1, 2, 3 };
		int target = 7;
		                                                     
		System.out.println(findtarget(arr, target, 0, arr.length-1));  //start=0;end=arr.length-1
	}

	static int findtarget(int[] arr, int target, int start, int end) {

		if (start > end) {
			return -1;
		}

		int mid = start + (end - start) / 2;
		if (arr[mid] == target) {
			return mid;
		}

		if (arr[start] < arr[mid]) {
			if (target > arr[start] && target < arr[mid]) {
				return findtarget(arr, target, start, mid - 1);
			} else {
				return findtarget(arr, target, mid + 1, end);
			}
		}

		if (target < arr[end] && target > arr[mid]) {
			return findtarget(arr, target, mid + 1, end);
		}

		return findtarget(arr, target, start, mid - 1);

	}

}
