package Interview_Questions;

public class Find_the_square_Root_of_a_number {

	public static void main(String[] args) {
		int n = 25;
		
		boolean x=squareroot(n);
		System.out.println(x);

	}

	static boolean squareroot(int n) {
		int start = 0;
		int end = n;
		while (start <= end) {

			int mid = (start + end) / 2;

			if (mid * mid == n) {
				return true;

			}

			if (mid * mid > n) {
				end = mid - 1;
			}
			else {
				start = mid + 1;
			}
		}
		return false;

	}
}
