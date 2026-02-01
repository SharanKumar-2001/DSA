package Combinations.com;

import java.util.ArrayList;

public class SubSequence_A_String {
	public static void main(String[] args) {
		
		String p="";
		String up="abc";
		sequence(p, up);
		System.out.println(p);
		System.out.println();
		
		System.out.println(sequence2(p, up));
		
		System.out.println(sequenceAscii(p, up));
	}
	
	//P-Processed Sting
	//UP- Unprocessed String
	
	static void sequence(String p,String up) {
		if(up.isEmpty()) {
			System.out.println(p);
			return;
		}
		char ch=up.charAt(0);
		sequence(ch+p, up.substring(1));
		sequence(p, up.substring(1));
	}
	
	// combination of alphabets
	static ArrayList<String> sequence2(String p,String up) {
		if(up.isEmpty()) {
			ArrayList<String> list=new ArrayList<String>();
			list.add(p);
			return list;
		}
		char ch=up.charAt(0);
		ArrayList<String> left=sequence2(ch+p, up.substring(1));
		ArrayList<String> right=sequence2(p, up.substring(1));
		
		left.addAll(right);
		return left;
	}

	
	
	// Attach Ascii values
	static ArrayList<String> sequenceAscii(String p,String up) {
		if(up.isEmpty()) {
			ArrayList<String> list=new ArrayList<String>();
			list.add(p);
			return list;
		}
		char ch=up.charAt(0);
		ArrayList<String> first=sequenceAscii(ch+p, up.substring(1));
		ArrayList<String> second=sequenceAscii(p, up.substring(1));
		ArrayList<String> third=sequenceAscii(p+(ch+0), up.substring(1));
		first.addAll(second);
		first.addAll(third);
		return first;
	}

}
