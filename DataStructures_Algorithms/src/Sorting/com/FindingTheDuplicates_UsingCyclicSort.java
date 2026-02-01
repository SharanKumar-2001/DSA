package Sorting.com;

public class FindingTheDuplicates_UsingCyclicSort {

	public static void main(String[] args) {

		int[] num = { 1, 3, 4, 2, 2 };

		System.out.println(duplicate(num));

	}

	static int duplicate(int[] num) {
		int i = 0;
		while (i < num.length) {
			if (num[i] != i + 1) {
				int correct = num[i] - 1;

				if (num[i] != num[correct]) {
					swap(num, i, correct);
				} else {
					return num[i];
				}
			} else {
				i++;
			}

		}

		return -1;
	}

	private static void swap(int[] num, int first, int second) {
		int temp = num[first];
		num[first] = num[second];
		num[second] = temp;

	}

}
