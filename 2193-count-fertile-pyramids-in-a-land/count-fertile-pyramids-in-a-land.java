class Solution {
    public int countPyramids(int[][] grid) {
        int total = count(grid);
        int m = grid.length;
        for (int i = 0, j = m - 1; i < j; i++, j--) {
            int[] tmp = grid[i];
            grid[i] = grid[j];
            grid[j] = tmp;
        }
        return total + count(grid);
    }

    private int count(int[][] grid) {
        int m = grid.length, n = grid[0].length, res = 0;
        int[][] dp = new int[m][n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) continue;
                if (i == m - 1 || j == 0 || j == n - 1) {
                    dp[i][j] = 1;
                } else {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j - 1],
                                   Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                }
                res += dp[i][j] - 1;
            }
        }
        return res;
    }
}