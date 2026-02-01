package recursion.com;

public class Skip_A_Element_From_A_Letter {

	public static void main(String[] args) {
	String up="abcad";
	String p="";
			
	skip(p, up);
	System.out.println(p);
	
	System.out.println(skip2(up));

	}
	//one process
	static void skip(String p,String up) {
		
		if(up.isEmpty()) {
			System.out.println(p);
			return ;
		}
		
		char ch=up.charAt(0);
		if(ch=='a') {
			skip(p, up.substring(1));
		}
		else {
			skip(p+ch, up.substring(1));
		}
		
	}
	
	//Another Process
	static String skip2(String up){
		if(up.isEmpty()) {
			return "";
			
		}
		
		char ch=up.charAt(0);
		if(ch=='a') {
			return skip2(up.substring(1));
		}
		else {
			return ch+skip2(up.substring(1));
		}
	}

}
