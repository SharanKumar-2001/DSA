package Sorting.com;

import java.util.ArrayList;
import java.util.List;

public class Finding_MoreDuplicates_usinCyclicSort {

	public static void main(String[] args) {
		
		int[] num= {1,2,3,4,4,5,5};
		
		System.out.println(missing(num));

	}

	static List<Integer> missing(int[] num) {

		int i = 0;
		while (i < num.length) {
			int correct = num[i] - 1;
			if (num[i] != num[correct]) {
				swap(num, i, correct);
			} else {
				i++;
			}
		}

		List<Integer> list = new ArrayList<Integer>();

		for (int index = 0; index < num.length; index++) {
			if (num[index] != index+1) {
				list.add(index);
			}
		}
		return list;

	}

	private static void swap(int[] num, int first, int second) {
		int temp = num[first];
		num[first] = num[second];
		num[second] = temp;

	}
}
