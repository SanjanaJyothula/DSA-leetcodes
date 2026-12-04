class Solution {
    private static final int MOD = 1337;

    // Calculates (base^exp) % MOD
    private int powMod(int base, int exp) {
        int result = 1;
        base %= MOD;
        for (int i = 0; i < exp; i++) {
            result = (result * base) % MOD;
        }
        return result;
    }

    public int superPow(int a, int[] b) {
        int res = 1;
        for (int digit : b) {
            res = (powMod(res, 10) * powMod(a, digit)) % MOD;
        }
        return res;
    }
}
