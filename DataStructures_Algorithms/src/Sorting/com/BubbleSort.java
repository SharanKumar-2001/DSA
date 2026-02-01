package Sorting.com;

import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {

		int num[] = { 9, 7, 5, 3, 1 };
		
		AnotherTechnique(num);
		System.out.println();

		int size = num.length;
		int temp = 0;
		boolean swapped;  
	/* it is taking for checking the elements are swapped. for example given array is sorted it is useful to break the loop it saves the time*/

		System.out.println("Array before sorting");
		for (int x : num) {
			System.out.print(x + ",");
		}

		for (int i = 0; i < size; i++) {
			swapped=false;
			for (int j = 0; j < size -1; j++) {
				if (num[j] > num[j + 1]) {
					temp = num[j];
					num[j] = num[j + 1];
					num[j + 1] = temp;
					swapped=true;
				}
			}
			if(!swapped) {
				break;
			}
		}
		System.out.println();
		System.out.println("Array after sorting");
		for (int x : num) {
			System.out.print(x + ",");
		}

	}
	
	static void AnotherTechnique(int[] num) {
		
		boolean swapped;
		int temp;
		for(int i=0;i<num.length;i++) {
			swapped=false;
			for(int j=1;j<num.length-i;j++) {
				if(num[j]<num[j-1]) {
					temp=num[j];
					num[j]=num[j-1];
					num[j-1]=temp;
					swapped=true;
				}
				
			}
			if(!swapped) {
				break;
			}
		}
		
		System.out.println(Arrays.toString(num));
		
	}

}
