package Sorting.com;

public class the_MergeSort {

	public static void main(String[] args) {
		int arr[] = {1,2,3,4,5};
		System.out.println("Before Merge Sort: ");
		for (int x : arr) {
			System.out.print(x);
		}

		mergesort(arr, 0, arr.length - 1);
		
		
        System.out.println();
		System.out.println("After Merge Sort: ");
		for (int x : arr) {
			System.out.print(x);
		}

	}

//	l=left
//	r=right

	private static void mergesort(int[] arr, int l, int r) {
	
		if(l-r==1) {
			return;
		}

		if (l < r) {
			int mid = (l + r) / 2;
			mergesort(arr, l, mid);
			mergesort(arr, mid + 1, r);

			merge(arr, l, mid, r);
		}
	}

	private static void merge(int[] arr, int l, int mid, int r) {
		
		int n1=mid-l+1;    //size of the new left array
		int n2=r-mid;      // size of the new right array

		int lArr[]=new int[n1];     // n1 array
		int rArr[]=new int[n2];     // n2 array
		
		for(int x=0;x<n1;x++) {
			lArr[x]=arr[l+x];    // Here we are coping the final array "n1" into the LeftArray
		}
		
		for(int x=0;x<n2;x++) {
			rArr[x]=arr[mid+1+x];   // Here we are coping the final array "n2" into tthe Right Array
		}
		
		
		int i=0;
		int j=0;
		int k=l;
		
		while(i<n1 && j<n2) {
			if(lArr[i] <= rArr[j]) {
				arr[k]=lArr[i];
				i++;
			}
			else {
				arr[k]=rArr[j];
				j++;
			}
			k++;
		}
		
		// If possible one of the array is not completed then remaining elements in left array -adding them in last for using this
		while(i<n1) {
			arr[k]=lArr[i];
			i++;
			k++;
			
		}
		// If possible one of the array is not completed then remaining elements in right array- adding them in last for using this	
		while(i<n2) {
			arr[k]=rArr[j];
			j++;
			k++;
		}
		
	}

}
