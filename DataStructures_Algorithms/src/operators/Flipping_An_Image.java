package operators;

import java.util.Arrays;

public class Flipping_An_Image {

	public static void main(String[] args) {
		int[][] image = { { 1, 1, 0 }, { 0, 1, 1 }, { 1, 0, 1 } };
		
		
		int [][] ans=flipAndInvertImage(image);
		
		for(int[] ans1:ans) {
			System.out.println(Arrays.toString(ans1));

		}

	}

	static int[][] flipAndInvertImage(int[][] image) {

		for (int[] row : image) {
			// reverse this array
			for (int i = 0; i < (image[0].length + 1) / 2; i++) {
				int temp = row[i]^1 ;
				row[i] = row[image[0].length - i - 1]^1;
				row[image[0].length - i - 1] = temp;
			}
		}

		return image;

	}
}
