class Solution {
    public int maxProfit(int n, int[][] ed, int[] sc) {
        int[] p = new int[n];
        for (int[] x : ed) {
            p[x[1]] |= 1 << x[0];
        }
        int sz = 1 << n;
        int[] dp = new int[sz];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int m = 0; m < sz; m++) {
            if (dp[m] < 0) continue;
            int c = Integer.bitCount(m) + 1;
            for (int i = 0; i < n; i++) {
                if ((m & (1 << i)) == 0 && (m & p[i]) == p[i]) {
                    int nm = m | (1 << i);
                    dp[nm] = Math.max(dp[nm], dp[m] + c * sc[i]);
                }
            }
        }
        return dp[sz - 1];
    }
}
