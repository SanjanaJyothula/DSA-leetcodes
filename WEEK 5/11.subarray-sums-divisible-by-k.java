class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int[] remCount = new int[k];
        remCount[0] = 1;

        int prefixMod = 0;
        int count = 0;

        for (int num : nums) {
            prefixMod = ((prefixMod + num) % k + k) % k;
            count += remCount[prefixMod];
            remCount[prefixMod]++;
        }

        return count;
    }
}
