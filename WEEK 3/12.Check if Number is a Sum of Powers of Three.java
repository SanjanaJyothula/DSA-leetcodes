class Solution {
    public boolean checkPowersOfThree(int n) {
        while (n > 0) {
            // Check the remainder when divided by 3 (the last digit in ternary)
            if (n % 3 == 2) {
                return false;
            }
            n /= 3;
        }
        return true;
    }
}
