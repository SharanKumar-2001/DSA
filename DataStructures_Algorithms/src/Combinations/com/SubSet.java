package Combinations.com;

import java.util.ArrayList;
import java.util.List;

public class SubSet {

	public static void main(String[] args) {
		int[] arr= {1,2,3};
		List<List<Integer>>ans=subset(arr);
		System.out.println(ans);
		System.out.println();
		
//		iterating lists from a list
		for(List<Integer> temp:ans) {
			System.out.println(temp);
		}

	}

	static List<List<Integer>> subset(int[] arr) {

		List<List<Integer>> outer = new ArrayList<>();
		outer.add(new ArrayList<>());

		for (int num : arr) {
			int n = outer.size();
			for (int i = 0; i < n; i++) {
				List<Integer> internal = new ArrayList<Integer>(outer.get(i));
				internal.add(num);
				outer.add(internal);
			}
		}

		return outer;

	}

}
