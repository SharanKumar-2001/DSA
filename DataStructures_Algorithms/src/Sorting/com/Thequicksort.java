package Sorting.com;

public class Thequicksort {

	public static void main(String[] args) {

		int[] arr = { 5, 6, 2, 3, 1, 8, 4 };

		quicksort(arr, 0, arr.length - 1);
		
		System.out.print("After Sorting: ");
		
		for(int x:arr) {
			System.out.print(x);
		}
		

	}

	public static void quicksort(int[] arr, int low, int high) {
		if (low < high) {
			int pi = partition(arr, low, high);
			quicksort(arr, low, pi - 1);
			quicksort(arr, pi + 1, high);
		}

	}

	private static int partition(int[] arr, int low, int high) {
		int pivot = arr[high];
		int i = low - 1;
		for (int j = low; j < high; j++) {
			if (arr[j] < pivot) {
				i++;
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;

			}
		}
		int temp = arr[i + 1];
		arr[i + 1] = arr[high];
		arr[high] = temp;
//        System.out.println(i+1);
		return i + 1;
	}

}
