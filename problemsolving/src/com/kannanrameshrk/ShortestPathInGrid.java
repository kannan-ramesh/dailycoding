package com.kannanrameshrk;

public class ShortestPathInGrid {
	static int minSteps=Integer.MAX_VALUE;
	public static void main(String[] args) {
//		 0 →opencell
//		 1 →blocked cell
//		 Start → (0,0)
//		 End →(n-1,m-1)
//		 You can move in 4 directions.
		
		 int[][] grid = {
		         {0, 1, 0},
		         {0, 0, 0},
		         {1, 0, 0}
		 };
		   //      ✅Output: 4
		 int n=grid.length,m=grid[0].length;
		 findMove(grid,0,0,n,m,0);
		int ans= minSteps==Integer.MAX_VALUE?-1:minSteps;
		 System.out.println(ans);
		
	}

	private static void findMove(int[][] grid, int row, int col, int n, int m, int steps) {
		if(row<0 || col<0 || row>=n || col>=m || grid[row][col]!=0) {
			return;
		}
		
		if(row==n-1 && col==m-1) {
			minSteps=Math.min(minSteps, steps);
			return;
		}
		grid[row][col]=-1;
		
		findMove(grid,row+1,col,n,m,steps+1);
		findMove(grid,row-1,col,n,m,steps+1);
		findMove(grid,row,col+1,n,m,steps+1);
		findMove(grid,row,col-1,n,m,steps+1);
		
		grid[row][col]=0;
	}
}
