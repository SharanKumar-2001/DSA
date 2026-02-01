package binary_search;

public class Find_the_smallestLetter_GreaterThanTarget {

	public static void main(String[] args) {
		char[] l = { 'a', 'b', 'c' };
		char target = 'b';
		System.out.println(nextGreatestElement(l, target));

	}

	static char nextGreatestElement(char[] l, char target) {
		int start = 0;
		int end = l.length - 1;

		while (start <= end) {
			int mid = (start + end) / 2;

			if (target<l[mid]) {
				end = mid - 1;
			} else {
				start = mid + 1;
			}
		}

		return l[start % l.length];

	}

}
