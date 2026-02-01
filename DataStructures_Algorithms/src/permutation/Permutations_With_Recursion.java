package permutation;

import java.util.ArrayList;

public class Permutations_With_Recursion {

	public static void main(String[] args) {
		String Unprocessed="abc";
		String processed="";
		
		permutation(processed, Unprocessed);
		System.out.println();
		
		ArrayList<String> ans=permutation1(processed, Unprocessed);
		System.out.println(ans);
		
		int count=permutationcount(processed, Unprocessed);
		System.out.println("The number of Permutations are : "+count);
		
//		System.out.println(processed);
		
//		String sk="sharan";
//		String s=sk.substring(0, 2);
//		System.out.println(s);
		

	}
	
	static void permutation(String p,String up){
		
		if(up.isEmpty()) {
			System.out.println(p);
			return;
		}
		
		char ch=up.charAt(0);
		for(int i=0;i<=p.length();i++) {
			String f=p.substring(0,i);
			String s=p.substring(i,p.length());
			permutation(f+ch+s, up.substring(1));
		}
	}
	
// Same but done in array list
	static ArrayList<String> permutation1(String p,String up){
		
		if(up.isEmpty()) {
			ArrayList<String> list=new ArrayList<>();
			list.add(p);
			return list;
		}
		
		ArrayList<String> ans=new ArrayList<String>();
		char ch=up.charAt(0);
		for(int i=0;i<=p.length();i++) {
			String f=p.substring(0,i);
			String s=p.substring(i,p.length());
			
			ans.addAll(permutation1(f+ch+s, up.substring(1)));
		}
		
		return ans;
	}
	
	//
static int permutationcount(String p,String up){
		int count=0;
		if(up.isEmpty()) {
			
			return 1;
		}
		
		char ch=up.charAt(0);
		for(int i=0;i<=p.length();i++) {
			String f=p.substring(0,i);
			String s=p.substring(i,p.length());
			count=count+permutationcount(f+ch+s, up.substring(1));
		}
		return count;
	}

}
