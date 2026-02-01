package Maze_BackTracking.com;

public class N_Queens_Problem {

	public static void main(String[] args) {

		int n = 4;
		boolean[][] board = new boolean[n][n];
		queen(board, 0);
		
	}

	static int queen(boolean[][] board, int row) {

		if (row == board.length) {
			display(board);
			System.out.println();
			return 1;

		}

		int count = 0;
		// Placing the queen and checking for every row and col
		for (int col = 0; col < board.length; col++) {
			if (IsSafe(board, row, col)) {
				board[row][col] = true;
				count += queen(board, row + 1);
				board[row][col] = false;
			}
		}
		return count;
	}

	private static boolean IsSafe(boolean[][] board, int row, int col) {

		// check vertical row
		for (int i = 0; i < row; i++) {
			if (board[i][col]) {
				return false;
			}
		}

		// check diagnol left
		int left = Math.min(row, col);
		for (int i = 1; i <= left; i++) {
			if (board[row - i][col - i]) {
				return false;
			}
		}

		// Check diagnol right
		int right = Math.min(row, board.length - col - 1);
		for (int i = 1; i <= right; i++) {
			if (board[row - i][col + i]) {
				return false;
			}
		}
		return true;
	}

	private static void display(boolean[][] board) {
		for (boolean[] row : board) {
			for (boolean element : row) {
				if (element) { // In board element is true so condition is true it prints the "Q".
					System.out.print("Q ");
				} else {
					System.out.print("X ");
				}
				
			}
			System.out.println();
		}
		

	}

}
