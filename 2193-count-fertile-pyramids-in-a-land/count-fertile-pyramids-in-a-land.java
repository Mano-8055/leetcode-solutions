class Solution {
    public int countPyramids(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        
        // Create a vertically flipped copy of the grid for inverse pyramids
        int[][] reversedGrid = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            reversedGrid[r] = grid[rows - 1 - r].clone();
        }
        
        return countNormalPyramids(grid) + countNormalPyramids(reversedGrid);
    }
    
    private int countNormalPyramids(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] dp = new int[rows][cols];
        int totalPlots = 0;
        
        // Copy bottom row as base case
        for (int c = 0; c < cols; c++) {
            dp[rows - 1][c] = grid[rows - 1][c];
        }
        
        // Fill DP table from second-to-last row up to row 0
        for (int r = rows - 2; r >= 0; r--) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    // Edge columns (c == 0 or c == cols - 1) cannot have both left and right children
                    if (c > 0 && c < cols - 1) {
                        dp[r][c] = 1 + Math.min(
                            dp[r + 1][c],
                            Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1])
                        );
                    } else {
                        dp[r][c] = 1;
                    }
                    
                    // A pyramid of height h gives (h - 1) valid pyramidal plots (heights 2..h)
                    totalPlots += dp[r][c] - 1;
                }
            }
        }
        
        return totalPlots;
    }
}