package array.com;

import java.util.Arrays;

public class search_in_2Darray {
	
	public static void main(String[] args) {
		int[][] arr= {
				{1,2,3}, //0-index
				{4,5,6}, //1-index
				{7,8,9}  //2-index
		};
		
		int target=5;
		
		int[] ans=search(arr, target);
		
		System.out.println(Arrays.toString(ans));
		System.out.println("The maximum element is: "+max(arr));
	}
	
	//searching in 2d- array

	private static int[] search(int[][] arr, int target) {
		
		for(int row=0;row<arr.length;row++) {
			for(int col=0;col<arr[row].length;col++) {
				if(target==arr[row][col]) {
					return new int[] {row,col};
				}
			}
		}
		return new int[] {-1,-1};
	}
	
	static int max(int[][] arr){
		int maxelement=arr[0][0]; //or we take Integer.MIN_VALUE 
		for(int row=0;row<arr.length;row++) {
			for(int col=0;col<arr[row].length;col++) {
				if(arr[row][col]>maxelement) {
					maxelement=arr[row][col];
				}
			}
		}
		return maxelement;
	}

	
	
	

}
