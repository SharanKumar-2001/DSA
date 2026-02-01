package Sorting.com;

public class SelectionSort {

	public static void main(String[] args) {

		int num[] = { 5, 4, 3, 2, 1 };
		int size = num.length;
		int temp = 0;
		int minindex = -1;
		
		 System.out.print("Before Sorting the Array: ");
			for (int x : num) {
				System.out.print(x + " ");
			}

		for (int i = 0; i < size - 1; i++) {
			minindex = i;
			for (int j = i + 1; j < size-i; j++) {
				if (num[minindex] > num[j]) {
					minindex = j;
				}
			}
			temp = num[minindex];
			num[minindex] = num[i];
			num[i] = temp;
		}
		
		System.out.println();
        System.out.print("After Sorting the Array: ");
		for (int x : num) {
			System.out.print(x + " ");
		}

	}

}
