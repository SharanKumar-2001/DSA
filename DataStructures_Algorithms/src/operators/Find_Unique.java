package operators;

public class Find_Unique {

	public static void main(String[] args) {
	int n[] = {1,2,3,4,3,2,1};
	
	System.out.println(find(n));

	}

	private static int find(int[] n) {
		int unique=0;
		
		for(int temp:n) {
			unique ^=temp;
		}
		return unique;
	}

}
