class Solution {
    public int divide(int dividend, int divisor) {
        // Handle the special overflow case
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        
        // Determine the sign of the result
        boolean negative = (dividend < 0) ^ (divisor < 0);
        
        // Convert to long to avoid overflow issues with absolute values
        long dvd = Math.abs((long) dividend);
        long dvs = Math.abs((long) divisor);
        
        int quotient = 0;
        
        while (dvd >= dvs) {
            long temp = dvs, multiple = 1;
            while (dvd >= (temp << 1)) {
                temp <<= 1;
                multiple <<= 1;
            }
            dvd -= temp;
            quotient += multiple;
        }
        
        return negative ? -quotient : quotient;
    }
}
