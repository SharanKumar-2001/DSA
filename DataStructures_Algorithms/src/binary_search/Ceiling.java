package binary_search;

public class Ceiling {

	// celing-----> returns the index of smallest number>=target
	public static void main(String[] args) {

		int[] a = { 2, 3, 5, 9, 14, 16, 18 };
		int target = 15;

		System.out.println(ceiling(a, target));
	}

	public static int ceiling(int[] a, int target) {

		int left = 0;
		int right = a.length - 1;

		while (left <= right) {
//but what if the target is greater than the greatest element in the array
			if (target > a[a.length - 1]) {
				return -1;
			}

			int mid = (left + right) / 2;

			if (a[mid] == target) {

				return mid;
			} else if (a[mid] < target) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}

		}

//		return (int)a[left];
		return left;
	}

}
