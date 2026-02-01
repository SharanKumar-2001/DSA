package recursion.com;

public class Find_Array_is_Sorted_OR_Not_using_recursion {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6, 10};

		System.out.println(IsSorted1(arr));
		System.out.println();
		System.out.println(IsSorted2(arr, 0));
	}

	// My code

	private static boolean IsSorted1(int[] arr) {

		return helper(arr, 0); // index Initially 0;
	}

	private static boolean helper(int[] arr, int index) {
		if (index == arr.length - 1) {
			return true;
		}
		if (arr[index] < arr[index + 1]) {
			return helper(arr, index + 1);
		}

		return false;
	}

	// Kunal Kushwaha code

	static boolean IsSorted2(int[] arr, int index) {

		// base condition
		if (index == arr.length - 1) {
			return true;
		}

		return arr[index] < arr[index + 1] && IsSorted2(arr, index + 1);
	}

}
