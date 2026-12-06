class Solution {
    public int kthGrammar(int n, int k) {
        if (n == 1) {
            return 0;
        }
        
        int length = 1 << (n - 2); // Length of the previous row (2^(n-2))
        
        if (k <= length) {
            // In the first half, the value is the same as in row n-1
            return kthGrammar(n - 1, k);
        } else {
            // In the second half, the value is inverted from row n-1
            return 1 - kthGrammar(n - 1, k - length);
        }
    }
}
