package recursion.com;

import java.util.ArrayList;

public class LinearSearch_Using_Recursion {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 5, 6, 7, 8, 9, 10 };
		int target = 5;

		System.out.println(find(arr, target, 0)); // Here 0 is index value

		System.out.println(find2(arr, target, arr.length - 1)); // here also index

		System.out.println();
		// here we are printing target value index
		System.out.println("The value is matche at index of : " + find3(arr, target, 0)); // index starting from 0;

		findallindex(arr, target, 0);
		System.out.println(list);
	}

	// Searching in forward direction

	private static boolean find(int[] arr, int target, int index) {

		if (index == arr.length) {
			return false;
		}

		return arr[index] == target || find(arr, target, index + 1);

	}

	// Searching in backward direction
	private static boolean find2(int[] arr, int target, int index) {

		if (index == -1) {
			return false;
		}

		return arr[index] == target || find2(arr, target, index - 1);

	}

	// You want to print index value instead true or false

	static int find3(int[] arr, int target, int index) {
		if (index == arr.length) {
			return -1;
		}
		if (arr[index] == target) {
			return index;
		}

		return find3(arr, target, index + 1);
	}

	static ArrayList<Integer> list = new ArrayList<Integer>();

	static void findallindex(int[] arr, int target, int index) {
		if (index == arr.length) {
			return;
		}

		if (arr[index] == target) {
			list.add(index);
		}

		findallindex(arr, target, index + 1);
	}

}
