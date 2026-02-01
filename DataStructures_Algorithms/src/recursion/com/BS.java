package recursion.com;

public class BS {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 5, 6, 10, 15, 20 };
		int target = 10;
		
		System.out.println(search(arr, target, 0, arr.length-1));

	}

	static int search(int[] arr, int target, int start, int end) {

		if (start > end) {
			return -1;
		}
		int mid = start + (end - start) / 2; // or (start+end)/2
		
		if(target==arr[mid]) {
			return mid;
			
		}

		if (target < arr[mid]) {
//			end=mid-1; here we use recursion so call the same method with pass the different arguents
			return search(arr, target, start, mid - 1);
		}

		return search(arr, target, mid + 1, end);

	}

}
