class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        
        for (int i = 1; i <= n; i++) {
            // ans[i >> 1] gets the count of bits of i / 2, 
            // and (i & 1) checks if the last bit is 1.
            ans[i] = ans[i >> 1] + (i & 1);
        }
        
        return ans;
    }
}
