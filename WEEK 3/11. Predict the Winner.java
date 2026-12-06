import java.util.Arrays;

class Solution {
    private Integer[][] memo;

    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        memo = new Integer[n][n];
        // Player 1 wins if the max score difference starting from index 0 to n-1 is >= 0
        return maxDiff(nums, 0, n - 1) >= 0;
    }

    private int maxDiff(int[] nums, int left, int right) {
        if (left == right) {
            return nums[left];
        }
        
        if (memo[left][right] != null) {
            return memo[left][right];
        }

        // Choose left or choose right, subtracting the opponent's optimal result from the remaining subarray
        int pickLeft = nums[left] - maxDiff(nums, left + 1, right);
        int pickRight = nums[right] - maxDiff(nums, left, right - 1);

        memo[left][right] = Math.max(pickLeft, pickRight);
        return memo[left][right];
    }
}
