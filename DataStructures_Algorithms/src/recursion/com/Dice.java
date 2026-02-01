package recursion.com;

import java.util.ArrayList;

public class Dice {

	public static void main(String[] args) {
		String Processed = "";
		int target = 4;
		dice(Processed, target);
		System.out.println(Processed);

		ArrayList<String> show = dicelist(Processed, target);
		System.out.println(show);
		
		// diceface method
		diceface(Processed, target, 8);
		System.out.println(Processed);

	}

	static void dice(String p, int target) {

		if (target == 0) {
			System.out.println(p);
			return;

		}

		for (int i = 1; i <= target && i <= 6; i++) {
			dice(p + i, target - i);
		}

	}

	static ArrayList<String> dicelist(String p, int target) {

		if (target == 0) {
			ArrayList<String> list = new ArrayList<>();
			list.add(p);
			return list;
		}

		ArrayList<String> ans = new ArrayList<String>();
		for (int i = 1; i <= 6 && i <= target; i++) {
			ArrayList<String> data = dicelist(p + i, target - i);
			ans.addAll(data);
		}
		return ans;
	}

	// which type of dice is not known like 6 faces, 8 faces etc;
	static void diceface(String p, int target,int face) {

		if (target == 0) {
			System.out.println(p);
			return;

		}

		for (int i = 1; i <= target && i <= face; i++) {
			diceface(p + i, target - i,face);
		}

	}

}
