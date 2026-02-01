package array.com;

public class wealth_check {
	public static void main(String[] args) {
		int[][] accounts = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		
	System.out.println(maximumwealth(accounts));
	}

	static int maximumwealth(int[][] accounts) {

		int ans = Integer.MIN_VALUE;

		for (int i = 0; i < accounts.length; i++) {
			int sum = 0;
			for (int j = 0; j < accounts[i].length; j++) {
				sum = sum + accounts[i][j];
			}
			if (sum > ans) {
				ans = sum;
			}
		}

		return ans;

	}
	
	//here we add the each row and get the highest row value
	
	//Another technique
	
	static int maximumwealth1(int[][] accounts) {

		int ans = Integer.MIN_VALUE;

		for (int[] ints:accounts) {
			int sum=0;
			for(int anint:ints ) {
				sum+=anint;
			}
			
			if(sum>ans) {
				ans=sum;
			}
		}

		return ans;

	}
	

}
