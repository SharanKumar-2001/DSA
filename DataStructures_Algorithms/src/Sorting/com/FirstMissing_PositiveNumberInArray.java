package Sorting.com;

public class FirstMissing_PositiveNumberInArray {
	public static void main(String[] args) {
		int[] num = { 3, 4, -1, 1 };

		System.out.println(firstMissingPositive(num));
	}

	static int firstMissingPositive(int[] num) {
		int i = 0;
		while (i < num.length) {
			int correct = num[i] - 1;

			if (num[i] > 0 && num[i] < num.length + 1 && num[i] != num[correct]) {
				swap(num, i, correct);
			}

			else {
				i++;
			}
		}

		for (int index = 0; index < num.length; index++) {
			if (num[index] != index + 1) {
				return index + 1;
			}
		}

		return num.length + 1;
	}

	private static void swap(int[] num, int first, int second) {
		int temp = num[first];
		num[first] = num[second];
		num[second] = temp;

	}

}
