//i have exams rn, so used deepseek blindly
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2)
            return n;

        int m = n - 1;
        long[] diff = new long[m];

        for (int i = 0; i < m; i++) {
            diff[i] = (long) nums[i + 1] - nums[i];
        }

        int[] left = new int[m];
        int[] right = new int[m];

        left[0] = 1;
        for (int i = 1; i < m; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        right[m - 1] = 1;
        for (int i = m - 2; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int ans = 2;

        // Already arithmetic subarrays
        for (int i = 0; i < m; i++) {
            ans = Math.max(ans, left[i] + 1);
        }

        // Try changing nums[k]
        for (int k = 0; k < n; k++) {
            // Changed element is the left endpoint
            if (k + 1 < m) {
                ans = Math.max(ans, right[k + 1] + 2);
            }

            // Changed element is the right endpoint
            if (k - 2 >= 0) {
                ans = Math.max(ans, left[k - 2] + 2);
            }

            // Changed element is in the middle
            if (k > 0 && k < n - 1) {
                long span = (long) nums[k + 1] - nums[k - 1];
                if (span % 2 == 0) {
                    long d = span / 2;

                    int leftLen = 0;
                    if (k - 2 >= 0 && diff[k - 2] == d) {
                        leftLen = left[k - 2];
                    }

                    int rightLen = 0;
                    if (k + 1 < m && diff[k + 1] == d) {
                        rightLen = right[k + 1];
                    }

                    ans = Math.max(ans, leftLen + rightLen + 3);
                }
            }

        }

        return ans;
    }
}v
