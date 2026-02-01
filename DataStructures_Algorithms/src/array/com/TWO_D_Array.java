package array.com;

import java.util.Arrays;
import java.util.Scanner;

public class TWO_D_Array {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		// Initialization of 2D array and it is static array
		int[][] arr = new int[3][3];
		
		//we take input dynamically from user
		
		for(int row=0;row<arr.length;row++) {
			for(int col=0;col<arr[row].length;col++) {         //here we write a term arr[row].length is derived in colnofixed class
				arr[row][col]=sc.nextInt ();
			}
		}
		// output or traverse the 2d array
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		
		}
		
		// Another traversal technique
		for(int[] temp:arr) {
			System.out.println(Arrays.toString(temp));
		}
		System.out.println();
		// traverse a row in 2Darray
		for(int i=0;i<arr.length;i++) {
			System.out.println(Arrays.toString(arr[i]));
		}
		
	
		// 2D Dynamic Array
//		int[][] arr2D = { { 1, 2, 3 }, // 0th index
//				        { 4, 5, 6 }, // 1st index
//				        { 7, 8, 9 } // 2nd index
//		};
         
		// print the elements in arr2D
		//System.out.println(Arrays.toString(arr2D[0]));
		
		System.out.println();
		
		
		

	}

}
