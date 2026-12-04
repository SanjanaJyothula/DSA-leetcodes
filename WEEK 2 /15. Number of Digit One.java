class Solution {
    public int countDigitOne(int n) {
        long count = 0;
        long m = 1; 
        
        while (m <= n) {
            long higher = n / (m * 10);
            long current = (n / m) % 10;
            long lower = n % m;
            
            if (current == 0) {
                count += higher * m;
            } else if (current == 1) {
                count += higher * m + lower + 1;
            } else {
                count += (higher + 1) * m;
            }
            
            
            if (m > Long.MAX_VALUE / 10) {
                break;
            }
            m *= 10;
        }
        
        return (int) count;
    }
}
