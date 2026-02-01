package operators;

public class Find_XOR_Number_InTheGivenRange {

	public static void main(String[] args) {
		int a=3,b=9;
		
		// Here we are using formula for find range XOR
		
		int ans=xor(b) ^ xor(a-1);
		System.out.println(ans);
		
		// this is another technique 
		int ans2=0;
		for(int i=a;i<=b;i++) {
			ans2=ans2^i;
		}
		System.out.println(ans2);

	}

	private static int xor(int a) {
		if(a%4==0) {
			return a;
		}
		
		if(a%4==1) {
			return 1;
		}
		
		if(a%4==2) {
			return a+1;
		}
		return 0;
	}

}
