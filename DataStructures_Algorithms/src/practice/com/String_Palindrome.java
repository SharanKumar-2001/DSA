package practice.com;

public class String_Palindrome {
	public static void main(String[] args) {
		String s="MADAM";
		
		System.out.println(isPalindrome(s));
		

	}
	
	static boolean isPalindrome(String s){
		
		if(s==null || s.length()==0) {
			return true;
		}
		s=s.toLowerCase();
		
		for(int i=0;i<s.length()/2;i++) {
			char start=s.charAt(i);
			char end=s.charAt(s.length()-1-i);
			
			if(start != end) {
				return false;
			}
		}
		
		return true;
		
	}

}
