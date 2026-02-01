package recursion.com;

import java.util.ArrayList;

/* In phone pad contains 0-9 numbers like
 * 1-abc
 * 2-def
 * 3-ghi
 * 4-jkl
 * 5-mno
 * 6-pqr
 * 7-stu
 * 8-vwx
 * 9-yz
 * now input is 12 then the output is combinations of abc and def
 * o/p :- ad,ae,af,bd,be,bf.cd,ce,cf*/

public class PhonePad_by_Google {
	public static void main(String[] args) {

		String processed = "";
		String unprocessed = "12";

		pad(processed, unprocessed);

		System.out.println(processed);
		
		System.out.println();
		
		ArrayList<String> all=pad2(processed, unprocessed);
		System.out.println(all);

	}

// Using iterator
	static void pad(String p, String up) {

		if (up.isEmpty()) {
			System.out.println(p);
			return;
		}

		int digit = up.charAt(0) - '0';
		for (int i = (digit - 1) * 3; i < digit * 3; i++) {
			char ch = (char) ('a' + i);
			pad(p + ch, up.substring(1));

		}

	}

	// using Array list
	static ArrayList<String> pad2(String p, String up) {

		if (up.isEmpty()) {
			ArrayList<String> list = new ArrayList<String>();
			list.add(p);

			return list;
		}
		ArrayList<String> ans = new ArrayList<String>();
		int digit = up.charAt(0) - '0';
		for (int i = (digit - 1) * 3; i < digit * 3; i++) {
			char ch = (char) ('a' + i);
			ArrayList<String> data = pad2(p + ch, up.substring(1));
			ans.addAll(data);
		}
		return ans;

	}

}
