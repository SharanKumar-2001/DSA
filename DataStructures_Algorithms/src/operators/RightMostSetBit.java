package operators;

public class RightMostSetBit {
	
	public static void main(String[] args) {
		int n=10;
		int ans= (n&-n);
		
		System.out.println(ans);
	}

}
