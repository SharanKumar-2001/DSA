package recursion.com;

public class Count_Zeros_in_a_number {

	public static void main(String[] args) {
	int n=10204010;
	
	System.out.println("The zeroes in the given number is: "+count(n));
	

	}
	static int count(int n) {
		return helper(n,0);       //Initially count=0;
	}
	private static int helper(int n, int c) {
		
		if(n==0) {
			return c;
		}
		int rem=n%10;
		if(rem==0) {
			return helper(n/10, c+1);
		}
		else {
			return helper(n/10, c);
		}
	}
	
	

}
