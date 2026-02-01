package recursion.com;

public class Reverse_The_Number_UsingRecursion {

	static int temp = 0;

	static void reverse(int n) {
		if (n == 0) {
			return;
		}
		while (n > 0) {
			int sum = n % 10;
			temp = temp * 10 + sum;
			n /= 10;
		}
	}

	public static void main(String[] args) {
		int n = 121;

		reverse(n);
		System.out.println(temp);
		
		System.out.println();
		System.out.println(rev2(n));
		System.out.println();
		System.out.println(isPalindrome(n));
	

	}
	
	// Another Technique 
	static int rev2(int n) {
		int digit=(int)Math.log10(n)+1;
		return helper(n,digit);
		
	}

	private static int helper(int n, int digit) {
		if(n%10==n) {
			return n;
		}
		
		int rem=n%10;
		
		return rem*(int)(Math.pow(10, digit-1))+helper(n/10, digit-1);
	}
	
	static boolean isPalindrome(int n) {
		if(n==rev2(n)) {
			return true;
		}
		return false;
	}

}
