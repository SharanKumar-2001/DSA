package binary_search;

public class PeakIndexOfMountainArray {           //mountain array is bitonic array
	public static void main(String[] args) {
		
		int[] arr= {1,2,3,4,5,4,3,2,1};
		System.out.println(peakIndex(arr));

	}

	// finding peak index using Binary search
	static int peakIndex(int[] arr) {

		int start = 0;
		int end = arr.length - 1;

		while (start < end) {
			int mid = (start + end) / 2;

			if (arr[mid] > arr[mid + 1]) {
				end = mid;
			} else {
				start = mid + 1;
			}

		}
		return start;

	}

	static void findpeak(int[] arr) {
		// finding peak index in mountain array using linear search
		int index = -1;

		int min = Integer.MIN_VALUE; // taking min value

		for (int i = 0; i <= arr.length - 1; i++) {
			if (min < arr[i]) {
				min = arr[i];
				index = i;

			}
		}

		System.out.println(index);
	}

}
