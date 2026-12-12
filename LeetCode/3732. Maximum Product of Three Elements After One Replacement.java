//used deepseek to understand and code
class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        // Case 1: product of three original elements (the replacement can be made
        // outside the chosen triple, or with the same value if n == 3).
        long maxTriple = Math.max(
            (long) nums[n - 1] * nums[n - 2] * nums[n - 3],
            (long) nums[0] * nums[1] * nums[n - 1]
        );

        // Case 2: use the replaced element together with two fixed elements.
        // The replaced value can be at most 100000 in absolute value.
        // We choose its sign so that the product is positive.
        long maxPairAbs = Math.max(
            Math.abs((long) nums[0] * nums[1]),
            Math.max(
                Math.abs((long) nums[n - 2] * nums[n - 1]),
                Math.abs((long) nums[0] * nums[n - 1])
            )
        );

        long candidate2 = 100000L * maxPairAbs;

        return Math.max(maxTriple, candidate2);
    }
}
