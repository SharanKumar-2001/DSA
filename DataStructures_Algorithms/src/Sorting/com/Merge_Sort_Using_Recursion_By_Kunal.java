package Sorting.com;

import java.util.Arrays;

public class Merge_Sort_Using_Recursion_By_Kunal {

	public static void main(String[] args) {
		int[] arr= {5,4,3,2,1};
		int[] ans=dividing(arr);
		System.out.println(Arrays.toString(ans));
		
		

	}
	
	static int[] dividing(int[] arr) {
		
		if(arr.length==1) {
			return arr;
		}
		
		int mid=arr.length/2;
		
		int[] left=dividing(Arrays.copyOfRange(arr, 0,mid));   // here 0 to mid the last one is exceed so that why we take mid as start in next array
		int[] right=dividing(Arrays.copyOfRange(arr, mid, arr.length));
		
		return mergesort(left,right);
		
	}

	private static int[] mergesort(int[] first,int[]second) {
		int[] mix=new int[first.length+second.length];
		
		int i=0;
		int j=0;
		int k=0;
		
		while(i<first.length && j<second.length) {
			if(first[i] <second[j]) {
				mix[k]=first[i];
				i++;
			}
			else {
				mix[k]=second[j];
				j++;
			}
			k++;
		}
		
		while(i<first.length) {
			mix[k]=first[i];
			i++;
			k++;
		}
		while(j<second.length) {
			mix[k]=second[j];
			j++;
			k++;
		}
		
		return mix;
	}

}
