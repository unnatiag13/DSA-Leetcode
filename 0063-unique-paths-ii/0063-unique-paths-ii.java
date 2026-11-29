class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int[][] dp = new int[obstacleGrid.length][obstacleGrid[0].length];
        for(int[] i:dp){
            Arrays.fill(i,-1);
        }
        return solve(obstacleGrid,0,0,dp);
    }
    public int solve(int[][] grid, int i,int j,int[][] dp){
        if(i>grid.length-1 || j>grid[0].length-1|| grid[i][j]==1){
            return 0;
        } 
        if(i==grid.length-1 && j==grid[0].length-1){
            return 1;
        }
        if(dp[i][j]!=-1) return dp[i][j];
        int a = solve(grid,i+1,j,dp);
        int b = solve(grid,i,j+1,dp);

        return dp[i][j] = a+b;
    }
}