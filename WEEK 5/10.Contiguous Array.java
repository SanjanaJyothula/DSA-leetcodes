import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);

        int count = 0;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            count += (nums[i] == 1) ? 1 : -1;

            if (firstIndex.containsKey(count)) {
                maxLen = Math.max(maxLen, i - firstIndex.get(count));
            } else {
                firstIndex.put(count, i);
            }
        }

        return maxLen;
    }
}
