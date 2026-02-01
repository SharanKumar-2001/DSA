package Sorting.com;

public class Find_MissingNumber_using_CyclicSort {
	public static void main(String[] args) {
		int[] num = { 4, 0, 1, 2 };
		
		System.out.println(missing(num));

	}

	static int missing(int[] num) {

		int i = 0;
		while (i < num.length) {
			int correct = num[i];
			if (num[i] < num.length && num[i] != num[correct]) {
				swap(num, i, correct);
			} else {
				i++;
			}
		}
		
		for(int index=0;index<num.length;index++) {
			if(num[index]!=index) {
				return index;
			}
		}
		return num.length;
		

	}

	private static void swap(int[] num, int first, int second) {
		int temp = num[first];
		num[first] = num[second];
		num[second] = temp;

	}

}
