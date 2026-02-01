package binary_search;

public class LinearSearch {
	public static void main(String[] args) {
		int target = 10;
		int a[] = { 1, 2, 3, 4, 5 };

		LinearSearch lr = new LinearSearch();
		int result = lr.ls(a, target);

		if (result != -1) {
			System.out.println("Matched the value at index: " + result);
		} else {
			System.out.println("Element not found");
		}
	}

	public int ls(int a[], int target) {

		for (int i = 0; i < a.length; i++) {
			if (a[i] == target) {
				return i;

			}
		}
		return -1;

	}
}
