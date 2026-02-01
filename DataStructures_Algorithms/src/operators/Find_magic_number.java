package operators;

public class Find_magic_number {
	
	public static void main(String[] args) {
		int n=6;
		
		int ans=0;
		int base=5;   //we take 5 as base because magic number rule.
		
		while(n>0) {
			
			int last=n&1;   //in binary format it gives the last digit
			n=n>>1;         // right shift operator ignore the last digit in binary format
			
			ans=ans+last*base;
			base=base*5;
			
		}
		
		System.out.println(ans);
	}

}
