package Sorting.com;

import java.util.Arrays;

public class InsertionSort {
	
	public static void main(String[] args) {
		
		int[] num= {4,5,1,2,3};
		
		insertion(num);
		System.out.println(Arrays.toString(num));
	}
	
	static void insertion(int[] num) {
		for(int i=0;i<num.length-1;i++) {
			for(int j=i+1;j>0;j--) {
				if(num[j]<num[j-1]) {
					swap(num,j,j-1);   //method for swapping
				}
				else {
					break;
				}
			}
		}
	}

	private static void swap(int[] num, int first, int second) {
		
		int temp=num[first];
		num[first]=num[second];
		num[second]=temp;
	}

}
