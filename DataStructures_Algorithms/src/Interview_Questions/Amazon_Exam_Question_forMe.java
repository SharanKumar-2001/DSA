package Interview_Questions;

import java.util.Arrays;

// this is not completed yet

public class Amazon_Exam_Question_forMe {

	public static void main(String[] args) {

		int[] arr = { 1, 7 };
		int size=arr.length;
//		int loop = 0;
//
//		System.out.println(Arrays.toString(sharing(arr, 0, arr.length - 1, loop)));
		
	
	

	}

	static int[] sharing(int[] arr, int start, int end, int loop) {

		if (start == arr.length) {
			return new int[] { -1 };
		}
//		if(arr[start]>arr[end]) {
//			return new int[] {arr[start],arr[end]};
//		}
		if (arr[start] != arr[end]) {
			arr[start]++;
			arr[end]--;
			arr = new int[] { arr[start], arr[end] };
			return sharing(arr, start, end, loop + 1);
		}
		if (arr[start] == arr[end]) {

			return new int[] { arr[start], arr[end], loop };
		}
		return arr;

	}

}
