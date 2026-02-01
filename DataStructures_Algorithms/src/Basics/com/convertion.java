package Basics.com;

public class convertion {
	public static void main(String[] args) {

		String s = "12";

		int digit = s.charAt(0) - '0';
		char ch = 'a';

		char n = (char) (ch + 0);

		System.out.println(digit);

		int n1 = Integer.parseInt(s);
		long n2 = Long.parseLong(s);
		
		String name=String.valueOf(n2);

	}

}
