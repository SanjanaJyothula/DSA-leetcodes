class Solution {
    public int integerReplacement(int n) {
        long num = n; // Use long to handle integer overflow when n = Integer.MAX_VALUE (n + 1)
        int count = 0;
        
        while (num > 1) {
            if (num % 2 == 0) {
                num /= 2;
            } else {
                // If num == 3 or (num + 1) is a multiple of 4, incrementing is better
                // except for special case where num == 3 (3 -> 2 -> 1 is 2 steps)
                if (num == 3 || (num & 2) == 0) {
                    num -= 1;
                } else {
                    num += 1;
                }
            }
            count++;
        }
        
        return count;
    }
}
