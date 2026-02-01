package array.com;

public class LinearSearch {
	public static void main(String[] args) {
		int target = 5;
		int a[] = { 1, 2, 3, 4, 5 };

		LinearSearch lr = new LinearSearch();
		int result = lr.ls(a, target);

		if (result != -1) {
			System.out.println("Matched the value at index: " + result);
		} else {
			System.out.println("Element not found");
		}
		
		
		System.out.println("The maximum number in arr is: "+lr.max(a));
		
	}

	public int ls(int a[], int target) {

		for (int i = 0; i < a.length; i++) {
			if (a[i] == target) {
				return i;

			}
		}
		return -1;

	}
	
	public int max(int[] a){
		int maxval=a[0];
		for(int i=1;i<a.length;i++) {
			if(a[i]>maxval) {
				maxval=a[i];
			}
		}
		return maxval;
	}
}
