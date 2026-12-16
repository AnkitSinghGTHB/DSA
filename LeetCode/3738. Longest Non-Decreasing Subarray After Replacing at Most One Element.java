class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        // left[i] = length of longest non-decreasing subarray ending at i
        int[] left = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // right[i] = length of longest non-decreasing subarray starting at i
        int[] right = new int[n];
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // No replacement needed
        int ans = 0;
        for (int len : left) {
            ans = Math.max(ans, len);
        }

        // Try replacing nums[k]
        for (int k = 0; k < n; k++) {
            int leftLen = (k > 0) ? left[k - 1] : 0;
            int rightLen = (k + 1 < n) ? right[k + 1] : 0;

            if (leftLen > 0 && rightLen > 0) {
                // Changed value must be >= nums[k-1] and <= nums[k+1]
                if (nums[k - 1] <= nums[k + 1]) {
                    ans = Math.max(ans, leftLen + 1 + rightLen);
                } else {
                    ans = Math.max(ans, Math.max(leftLen + 1, rightLen + 1));
                }
            } else {
                ans = Math.max(ans, leftLen + 1 + rightLen);
            }
        }

        return ans;
    }
}
