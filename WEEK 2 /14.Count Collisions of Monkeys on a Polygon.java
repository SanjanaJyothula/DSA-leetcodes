class Solution {
    public int monkeyMove(int n) {
        long MOD = 1_000_000_007;
        long totalWays = power(2, n, MOD);
        
        // Subtract the 2 cases where no collision occurs (all clockwise or all counter-clockwise)
        long result = (totalWays - 2 + MOD) % MOD;
        return (int) result;
    }
    
    // Helper function to calculate (base^exp) % mod in O(log exp) time
    private long power(long base, long exp, long mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = (res * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}
