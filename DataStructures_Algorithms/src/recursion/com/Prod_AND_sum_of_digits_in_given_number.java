package recursion.com;

public class Prod_AND_sum_of_digits_in_given_number {

	
	public static void main(String[] args) {
		int n=505;
		System.out.println(prod(n));
	}
	
	static int sum(int n) {
		if(n==0) {
			return 0;
		}
		
		return (n%10)+sum(n/10);
	}
	
	static int prod(int n){
		if(n%10==n) {
			return n;
		}
		
		return (n%10)*prod(n/10);
	}
}
