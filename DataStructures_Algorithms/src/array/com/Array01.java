package array.com;

import java.util.Arrays;
import java.util.Scanner;

public class Array01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a[]=new int[5];

	//	int a[] = { 1, 2, 3, 4, 5 };
//		System.out.println("Give the target number present in the above array: ");
//		int target = sc.nextInt();
//
//		for (int i = 0; i < a.length; i++) {
//			if (target == a[i]) {
//				System.out.println("Target matched");
//
//			}
//
//		}
		System.out.println("Enter the array values: ");
		
		// for loop for taking the input values
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		
		// In build method to print/traverse the arrays
		System.out.println(Arrays.toString(a));
		
		for(int temp:a) {
			System.out.println(temp);
		}

		sc.close();

	}

}
