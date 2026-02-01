package binary_search;

public class searchIN_a_string {

	public static void main(String[] args) {
		String name = "sharan";
		char target = 's';
		System.out.println(search1(name, target));
		
	
		
	}

	static boolean search1(String name, char target) {

		if (name.length() == 0) {
			return false;
		}

		for (int i = 0; i < name.length(); i++) {
			if (target == name.charAt(i)) {
				return true;

			}
		}
		return false;

	  }
	
	static boolean search2(String name,char target){
		for( char c:name.toCharArray()) {
			if(c==target) {
				return true;
			}
			
		}
		return false;
	}
	
	

   }

