package recursion.com;

public class Number_Recursion {
	public static void main(String[] args) {
		
		print1(1);
	}

	private static void print1(int num) {
		System.out.println(num);
		print2(2);
		
	}

	private static void print2(int num) {
		System.out.println(num);
		print3(3);
		
	}
	
	private static void print3(int num) {
		System.out.println(num);
		print4(4);
		
	}
	
	private static void print4(int num) {
		System.out.println(num);
		print5(5);
		
	}
	
	private static void print5(int num) {
		System.out.println(num);
		
		
	}

}
