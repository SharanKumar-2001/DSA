package practice.com;

public class Alphabets {
	public static void main(String[] args) {
//		char ch='a';
//		System.out.println(ch);
		String series=" ";
		for(int i=0;i<26;i++) {
			char ch=(char) ('a'+i);
			System.out.print(ch+series);
		}
	}

}
