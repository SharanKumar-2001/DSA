package array.com;

import java.util.Arrays;
import java.util.Scanner;

public class stringArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String[] arr=new String[4];
		
		System.out.println("Enter the elements: ");
		//we take input here using for-loop
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.next();
		}
		
		System.out.println(Arrays.toString(arr));
		
		sc.close();
	}
	

}
