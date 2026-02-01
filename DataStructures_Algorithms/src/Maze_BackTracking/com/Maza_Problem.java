package Maze_BackTracking.com;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Maza_Problem {

	/*
	 * Coming to the maze problem there is an 2D array we are at starting point we
	 * want to go last point by using right and down steps only
	 */

	public static void main(String[] args) {
		// print ways
		int ans = count(3, 3); // here index starting from (3,3) to(1,1), it is 3*3 2D array
		System.out.println(ans);

		// print direction
		String processed = "";
		path(processed, 3, 3);
		System.out.println(processed);

		// print direction in arraylist
		ArrayList<String> ways = path2(processed, 3, 3);
		System.out.println(ways);

		// print direction in horizontal,vertical,diagnol

		ArrayList<String> listways = pathDiagnol(processed, 3, 3);
		System.out.println(listways);

	}

	// It gives the how many ways in numbers format
	static int count(int r, int c) {

		if (r == 1 || c == 1) {
			return 1;
		}

		int left = count(r - 1, c);
		int right = count(r, c - 1);

		return left + right;
	}

	/*
	 * here it prints the how many ways in right and down manner It means it prints
	 * directions
	 */
	static void path(String p, int r, int c) {

		if (r == 1 && c == 1) {
			System.out.println(p);
			return;
		}

		if (r > 1) {
			path(p + 'D', r - 1, c);

		}
		if (c > 1) {
			path(p + 'R', r, c - 1);
		}

	}

	/*
	 * here it prints the how many ways in right and down manner It means it prints
	 * directions It is same but it prints in array list format
	 */

	static ArrayList<String> path2(String p, int r, int c) {

		if (r == 1 && c == 1) {
			ArrayList<String> list = new ArrayList<>();
			list.add(p);
			return list;
		}

		ArrayList<String> ans = new ArrayList<String>();
		if (r > 1) {
			ArrayList<String> down = path2(p + 'D', r - 1, c);
			ans.addAll(down);
		}
		if (c > 1) {
			ArrayList<String> right = path2(p + 'R', r, c - 1);
			ans.addAll(right);
		}

		return ans;
	}

	/*
	 * here it prints the how many ways in right-Horzontal and down-vertical,
	 * diagnol manner It means it prints directions It is same but it prints in
	 * array list format vertical-V-down, Horizontal-H-right, Diagnol-D-Cross
	 */

	static ArrayList<String> pathDiagnol(String p, int r, int c) {

		if (r == 1 && c == 1) {
			ArrayList<String> list = new ArrayList<>();
			list.add(p);
			return list;
		}

		ArrayList<String> ans1 = new ArrayList<String>();

		if (r > 1 && c > 1) {
			ArrayList<String> diagnol = pathDiagnol(p +'D', r - 1, c - 1);
			ans1.addAll(diagnol);
		}
		if (r > 1) {
			ArrayList<String> down = pathDiagnol(p +'V', r - 1, c);
			ans1.addAll(down);
		}
		if (c > 1) {
			ArrayList<String> right = pathDiagnol(p +'H', r, c - 1);
			ans1.addAll(right);
		}

		return ans1;
	}

}
