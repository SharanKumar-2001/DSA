package array.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Multi_array_list {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
         
		System.out.println("Enter the elements into the list: ");
		// Initialisation a new arraylist in a arraylist
		for (int i = 0; i < 3; i++) {
			arr.add(new ArrayList<>());
		}

		// input
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				arr.get(i).add(sc.nextInt());
			}
		}

		// traversal the array
		for (int i = 0; i < 3; i++) {
			System.out.println(arr.get(i));
		}
		
		System.out.println(arr);

	}

}
