package Sorting.com;

import java.util.Arrays;

public class sorting {
	
	public static void main(String[] args) {
		int[] num= {3,1,2,4};
		
		bubblesort(num);
		
		System.out.println();
		insertionsort(num);
		
		System.out.println();
		cyclicsort(num);
	}
	
	//Bubble sort
	static void bubblesort (int[] num) {
		
		for(int i=0;i<num.length;i++) {
			for(int j=0;j<num.length-1;j++) {
				if(num[j]>num[j+1]) {
					swap(num,j,j+1);
				}
			}
			
		}
		System.out.println(Arrays.toString(num));
	}
	
	//selection sort
	static void selectionsort(int[] num) {
		
		
	}
	
	//Insertion Sort
	static void insertionsort(int[] num){
		
		for(int i=0;i<num.length;i++) {
			for(int j=1;j>0;j--) {
				if(num[j]<num[j-1]) {
					swap(num, j, j-1);
				}
				
			}
		}
		System.out.println(Arrays.toString(num));
	}
	
	//Cyclic sort
	static void cyclicsort(int[] num){
		
		int i=0;
		while(i<num.length) {
			int correct=num[i]-1;
			
			if(num[i] != num[correct]) {
				swap(num, i, correct);
			}
			else {
				i++;
			}
		}
		System.out.println(Arrays.toString(num));
	}

  // Swapping technique method
	private static void swap(int[] num, int first, int second) {
		
		int temp=num[first];
		num[first]=num[second];
		num[second]=temp;
		
	}

}
