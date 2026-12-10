import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indexMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            indexMap.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldValue = op[0];
            int newValue = op[1];

            int idx = indexMap.get(oldValue);

            nums[idx] = newValue;
            indexMap.remove(oldValue);
            indexMap.put(newValue, idx);
        }

        return nums;
    }
}
