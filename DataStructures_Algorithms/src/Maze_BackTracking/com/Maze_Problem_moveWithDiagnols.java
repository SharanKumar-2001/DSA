package Maze_BackTracking.com;

import java.util.ArrayList;

/*
 * here it prints the how many ways in right-Horzontal and down-vertical,
 * diagnol manner It means it prints directions It is same but it prints in
 * array list format vertical-V-down, Horizontal-H-right, Diagnol-D-Cross
 */

public class Maze_Problem_moveWithDiagnols {
	public static void main(String[] args) {
		String processed="";
		ArrayList<String>ways=pathDiagnol(processed, 3, 3);
		System.out.println(ways);
		
		
	}

	static ArrayList<String> pathDiagnol(String p, int r, int c) {

		if (r == 1 && c == 1) {
			ArrayList<String> list = new ArrayList<>();
			list.add(p);
			return list;
		}

		ArrayList<String> ans1 = new ArrayList<String>();

		if (r > 1 && c > 1) {
			ArrayList<String> diagnol = pathDiagnol(p + 'D', r - 1, c - 1);
			ans1.addAll(diagnol);
		}
		if (r > 1) {
			ArrayList<String> down = pathDiagnol(p + 'V', r - 1, c);
			ans1.addAll(down);
		}
		if (c > 1) {
			ArrayList<String> right = pathDiagnol(p + 'H', r, c - 1);
			ans1.addAll(right);
		}

		return ans1;
	}
}
