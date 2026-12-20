//note: this is assisted by deepseek
class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfSubarrayMaximums(nums) - sumOfSubarrayMinimums(nums);
    }

    private long sumOfSubarrayMinimums(int[] nums) {
        int n = nums.length;
        int[] prev = new int[n];
        int[] next = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        // Previous strictly smaller element
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            prev[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();

        // Next smaller-or-equal element
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                stack.pop();
            }
            next[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            long leftChoices = i - prev[i];
            long rightChoices = next[i] - i;
            sum += (long) nums[i] * leftChoices * rightChoices;
        }
        return sum;
    }

    private long sumOfSubarrayMaximums(int[] nums) {
        int n = nums.length;
        int[] prev = new int[n];
        int[] next = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        // Previous strictly greater element
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }
            prev[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();

        // Next greater-or-equal element
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                stack.pop();
            }
            next[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            long leftChoices = i - prev[i];
            long rightChoices = next[i] - i;
            sum += (long) nums[i] * leftChoices * rightChoices;
        }
        return sum;
    }
}
