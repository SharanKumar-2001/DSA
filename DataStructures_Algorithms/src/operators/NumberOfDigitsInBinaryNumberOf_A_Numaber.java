package operators;

public class NumberOfDigitsInBinaryNumberOf_A_Numaber {

	public static void main(String[] args) {
		int n=1000;
		
		int b=10;
		
		int ans=(int)(Math.log(n)/Math.log(b))+1;
		
		System.out.println(ans);

	}

}
