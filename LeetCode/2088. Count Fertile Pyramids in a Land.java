class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        long ans = 0;
        // deepseek answer
        // Downward-growing pyramids: apex on top
        int[][] dp = new int[m][n];

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) continue;

                int left = (i + 1 < m && j - 1 >= 0) ? dp[i + 1][j - 1] : 0;
                int mid  = (i + 1 < m) ? dp[i + 1][j] : 0;
                int right = (i + 1 < m && j + 1 < n) ? dp[i + 1][j + 1] : 0;

                dp[i][j] = 1 + Math.min(left, Math.min(mid, right));
                ans += dp[i][j] - 1;
            }
        }

        // Upward-growing inverse pyramids: apex on bottom
        dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) continue;

                int left = (i - 1 >= 0 && j - 1 >= 0) ? dp[i - 1][j - 1] : 0;
                int mid  = (i - 1 >= 0) ? dp[i - 1][j] : 0;
                int right = (i - 1 >= 0 && j + 1 < n) ? dp[i - 1][j + 1] : 0;

                dp[i][j] = 1 + Math.min(left, Math.min(mid, right));
                ans += dp[i][j] - 1;
            }
        }

        return (int) ans;
    }
}
