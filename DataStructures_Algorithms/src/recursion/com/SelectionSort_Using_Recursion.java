package recursion.com;

import java.util.Arrays;

public class SelectionSort_Using_Recursion {

	public static void main(String[] args) {
		int[] arr= {5,4,3,2,1};
		selection(arr, arr.length, 0, 0);
		System.out.println(Arrays.toString(arr));
		

	}
	
	static void selection(int[] arr,int r,int c,int max){  //here r=arr.length,c=column value initially it is 0, max element initially 0
		if(r==0) {
			return;
		}
		if(r>c) {   //c<r both are same
			if(arr[c] >arr[max]) {
				selection(arr, r, c+1, c);  // find the max value then it changes to index of max that is c,because here c act as index
			}
			else {
				selection(arr, r, c+1, max);  //can't find max move forward
			}
		}
		else {
			int temp=arr[max];
			arr[max]=arr[r-1];
			arr[r-1]=temp;
			selection(arr, r-1, 0, 0);     //for further iterations col =0, max=0 , beacause there new array and length also changed so r-1;
			
		}
		
		
		
	}

}
