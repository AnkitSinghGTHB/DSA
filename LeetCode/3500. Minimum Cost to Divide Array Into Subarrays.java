class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        //ok so this is what i understood, we have subarrays, but dp using would
        //result in some problem if we do directly so then we can maybe
        //theres something called li chao tree mentioned in the topics too
        //i need to see what it does etc

        //i asked deepseek to solve it for me, i cant really understand what it
        //has to do with all these rn, will use my brain later
        
        int n = nums.length;

        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] suffixCost = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            suffixCost[i] = suffixCost[i + 1] + cost[i];
        }

        final long INF = Long.MAX_VALUE / 4;
        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int l = 0; l < i; l++) {
                long segmentCostSum = prefCost[i] - prefCost[l];
                long add = prefNums[i] * segmentCostSum;

                if (l > 0) {
                    add += (long) k * suffixCost[l];
                }

                dp[i] = Math.min(dp[i], dp[l] + add);
            }
        }

        return dp[n] + (long) k * prefCost[n];
    }
}
