package recursion.com;

import java.util.ArrayList;

public class ArrayList_ReturnType {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 5, 6, 7, 8, 9, 10 };
		int target = 5;

		/*
		 * The question is if target is matched print the index of target or print the target value.
		 * Now, if target is not matched print the overall list
		 */

		System.out.println(findIndex(arr, target, 0, new ArrayList<Integer>()));
		System.out.println(findIndex1(arr, target, 0));
	}
	
	//This good approach

	static ArrayList<Integer> findIndex(int[] arr, int target, int index, ArrayList<Integer> list) {
		if (index == arr.length) {
			return list;

		}

		if (arr[index] == target) {
			list.add(index);
		}

		return findIndex(arr, target, index + 1, list);

	}
	
	//This is also good but here we creating Array list multiple types because loop is running ; Every loop its create new Array list
	static ArrayList<Integer> findIndex1(int[] arr,int target,int index){
		
		ArrayList<Integer> list=new ArrayList<Integer>();
		if(index==arr.length) {
			return list;
			
		}
		
		if(target==arr[index]) {
			 list.add(index);
		}
		
		ArrayList<Integer> ansFromBelowCalls=findIndex1(arr, target, index+1);
		list.addAll(ansFromBelowCalls);
		return list;
		
	}

}
