package practice.com;

import java.util.Arrays;

public class bubblesort {
	
	public static void main(String[] args) {
		int[] arr= {1,2,3,1,2,3};
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1-i;j++){     //for(int j=0;j<arr.length-1;j++)--It takes a another check take means another loop to check		
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		
		System.out.println(Arrays.toString(arr));
	}

}
