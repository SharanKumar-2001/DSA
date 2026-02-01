package operators;

public class Number_Of_Set_Bits_In_A_Number {

	public static void main(String[] args) {
	int n=10;
	System.out.println(Integer.toBinaryString(n));
	
	int ans=setBits(n);
	
	System.out.println(ans);

	}

	private static int setBits(int n) {
		int count=0;
		while(n>0) {
			count++;
			n=n-(n&(-n));
		}
		return count;
	}

}
