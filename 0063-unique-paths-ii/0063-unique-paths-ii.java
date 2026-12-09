class Solution {


    // Correct but giving TLE at 31/43 solution 
    // public static int count(int[][] obstacleGrid, int row, int col){
    //     //Base cases

    //     // if curr box is end row or col
    //     if(row == obstacleGrid.length || col == obstacleGrid[0].length){
    //         return 0;
    //     }

    //     // If curr box is obstacle
    //     if(obstacleGrid[row][col] == 1){
    //         return 0;
    //     }

    //     // if curr box is end
    //     if(row == obstacleGrid.length-1 && col == obstacleGrid[0].length-1){
    //         return 1;
    //     }
        
    //     int right =  count(obstacleGrid, row, col+1);
    //     int down =  count(obstacleGrid, row +1, col);
    //     return right + down;
    // }



//Using DP
    public static int count(int[][] grid, int row, int col, int[][] dp) {
        int m = grid.length;
        int n = grid[0].length;
        // Out of bounds
        if (row >= m || col >= n) {
            return 0;
        }
        // Obstacle
        if (grid[row][col] == 1) {
            return 0;
        }
        // Destination reached
        if (row == m - 1 && col == n - 1) {
            return 1;
        }
        // Already calculated
        if (dp[row][col] != -1) {
            return dp[row][col];
        }

        int right = count(grid, row, col + 1, dp);
        int down = count(grid, row + 1, col, dp);

        // Store the result
        return dp[row][col] = right + down;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        // return count(obstacleGrid, 0,0);
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[][] dp = new int[m][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return count(obstacleGrid, 0, 0, dp);
    }
}