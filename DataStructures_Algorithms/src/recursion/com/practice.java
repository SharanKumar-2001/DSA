package recursion.com;

public class practice {
	public static void main(String[] args) {
		int n = 12356;
		int digit = (int) Math.log10(n) + 1; // converting decimal to accurate value and add the +1 then it gives how
												// many numbers in N.
		System.out.println(digit);

		System.out.println(Math.pow(2, 5));

		double pow = myPow(2, 5);
		System.out.println(pow);
	}

	static double myPow(double x, int n) {
		if (n == 0) {
			return 1;
		}

		return x * myPow(x, n - 1);

	}
  
	// happy number
	public boolean isHappy(int n) {
		
		
		return false;

	}

}
