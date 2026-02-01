package Interview_Questions;

public class GCD_LCM {

	public static void main(String[] args) {
		int a = 9;
		int b = 18;
		System.out.println(gcd(a, b));
		System.out.println(LCM(a, b));

	}

	// GCD means HCF
	// It gives the Highest common factor from given numbers
	static int gcd(int a, int b) {
		if (a == 0) {
			return b;
		}
		return gcd(b % a, a);
	}

	// It gives the number is divisible in both numbers is LCM
	static int LCM(int a, int b) {
		return a * b / gcd(a, b);

	}

}
