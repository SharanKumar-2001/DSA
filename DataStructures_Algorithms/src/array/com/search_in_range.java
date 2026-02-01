package array.com;

import java.util.Arrays;

public class search_in_range {
	
	public static void main(String[] args) {
		int[]arr= {1,5,6,7,9};
		
		int target=6;
		
		System.out.println(search(arr,target,1,4));
	}

	private static int search(int[] arr, int target, int start, int end) {
		for(int i=start;i<=end;i++) {
			if(target==arr[i]) {
				//System.out.print("The element is matched At the index: ");
				//return i;
				System.out.print("The targeted Element is in the array, then the element is: :");
				return target;
			}
		}
		System.out.print("Element not found: ");
		return -1;
		
	}
	

}
