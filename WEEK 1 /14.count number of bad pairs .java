import java.util.HashMap;
import java.util.Map;

class Solution {
    public long countBadPairs(int[] nums) {
        long n = nums.length;
        long totalPairs = (n * (n - 1)) / 2;
        long goodPairs = 0;
        
        Map<Integer, Long> freqMap = new HashMap<>();
        
        for (int i = 0; i < n; i++) {
            int val = nums[i] - i;
            // If we've seen this value before, those indices form good pairs with the current index
            if (freqMap.containsKey(val)) {
                goodPairs += freqMap.get(val);
            }
            // Update the frequency map
            freqMap.put(val, freqMap.getOrDefault(val, 0L) + 1);
        }
        
        return totalPairs - goodPairs;
    }
}
