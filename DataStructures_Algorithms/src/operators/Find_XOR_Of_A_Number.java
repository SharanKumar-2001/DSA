package operators;

public class Find_XOR_Of_A_Number {
	public static void main(String[] args) {
		int n=1;
		int ans=xor(n);
		System.out.println("The Number is "+n+", And The XOR of a given number is: "+ans);
	}

	private static int xor(int n) {
		if(n%4==0) {
			return n;
		}
		
		if(n%4==1) {
			return 1;
		}
		
		if(n%4==2) {
			return n+1;
		}
		
		/* 
		 * if(n%4==3){
		 * return o;
		 * }
		 */
		//here we directly giving return zero
		return 0;
	}

}
