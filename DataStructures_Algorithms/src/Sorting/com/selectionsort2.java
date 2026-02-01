package Sorting.com;

import java.util.Arrays;

public class selectionsort2 {
	
	public static void main(String[] args) {
		
		int[] num= {5,3,4,2,1};
		
		for(int i=0;i<num.length;i++) {
			int end=num.length-i-1;
			
			int maxIndex=maxIndex(num, 0, end);
			swapping(num, maxIndex, end);
			
			
		}
		
		System.out.println(Arrays.toString(num));
		
		
	}
	
	static void swapping(int[] num,int maxIndex,int end){
		int temp=num[maxIndex];
		num[maxIndex]=num[end];
		num[end]=temp;
	}
	
	static int maxIndex(int[] num, int start,int end){
		int max=start;
		
		for(int i=start;i<=end;i++) {
			if(num[max]<num[i]) {
				max=i;
			}
		}
		return max;
	}

}
