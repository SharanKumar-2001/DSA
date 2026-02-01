package Maze_BackTracking.com;

/* Now here we take the 2D arrays with 3*3 matrix 
 * index starts with 0 to 2
 * Initially row starts with 0 and column starts with 0
 * When we are moving forward we reach the obstacle means here false 
 * then we cancel the next call or that way
 * Finally we find the number ways  */

public class Maze_problem_With_Obstacles_UsingBackTracking {
	public static void main(String[] args) {
		String proccessed = "";
		boolean board[][] = { { true, true, true }, { true, true, true }, { true, true, true } };

		pathRestrictions(proccessed, board, 0, 0);

	}

	static void pathRestrictions(String p, boolean[][] maze, int r, int c) {
		if (r == maze.length - 1 && c == maze[0].length - 1) {
			System.out.println(p);
			return;
		}
		if (maze[r][c]==false) { // if(!maze[r][c])
			return;
		}
		//I am considering this block in my path
		maze[r][c]=false;

		if (r < maze.length - 1) {

			pathRestrictions(p + 'D', maze, r + 1, c);
		}
		if (c < maze[0].length - 1) {

			pathRestrictions(p + 'R', maze, r, c + 1);
		}
		
		if (r >0) {

			pathRestrictions(p + 'U', maze, r - 1, c);
		}
		
		if (c >0) {

			pathRestrictions(p + 'L', maze, r, c-1);
		}
		
		
		// this line is where the function will be over
		//so before the function gets removed, also remove the changes that were made by that function
		maze[r][c]=true;

	}

}
