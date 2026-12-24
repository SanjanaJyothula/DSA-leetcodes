import java.util.TreeSet;

class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int m = matrix.length;
        int n = matrix[0].length;
        int ans = Integer.MIN_VALUE;

        // Fix top and bottom rows, accumulate column sums
        for (int top = 0; top < m; top++) {
            int[] colSum = new int[n];
            for (int bottom = top; bottom < m; bottom++) {
                for (int c = 0; c < n; c++) {
                    colSum[c] += matrix[bottom][c];
                }

                // Max subarray sum <= k on colSum
                TreeSet<Integer> prefixSums = new TreeSet<>();
                prefixSums.add(0);
                int prefix = 0;

                for (int sum : colSum) {
                    prefix += sum;
                    Integer target = prefixSums.ceiling(prefix - k);
                    if (target != null) {
                        ans = Math.max(ans, prefix - target);
                    }
                    prefixSums.add(prefix);
                }
            }
        }

        return ans;
    }
}
