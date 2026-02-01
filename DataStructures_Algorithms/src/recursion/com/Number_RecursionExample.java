package recursion.com;

public class Number_RecursionExample {
	public static void main(String[] args) {
		
		print(1);
	}

	private static void print(int num) {
		
		if(num == 5) {
			System.out.println(5);
		    return ;
		}
		System.out.println(num);
		print(num+1);
	}
	
	

}
