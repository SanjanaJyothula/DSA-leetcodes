class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        backtrack(0, new boolean[n], new boolean[2 * n], new boolean[2 * n], new int[n], result, n);
        return result;
    }
    
    private void backtrack(int row, boolean[] cols, boolean[] d1, boolean[] d2, int[] board, List<List<String>> result, int n) {
        if (row == n) {
            List<String> current = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                char[] rowChars = new char[n];
                Arrays.fill(rowChars, '.');
                rowChars[board[i]] = 'Q';
                current.add(new String(rowChars));
            }
            result.add(current);
            return;
        }
        
        for (int col = 0; col < n; col++) {
            int id1 = row - col + n;
            int id2 = row + col;
            if (cols[col] || d1[id1] || d2[id2]) {
                continue;
            }
            
            cols[col] = true;
            d1[id1] = true;
            d2[id2] = true;
            board[row] = col;
            
            backtrack(row + 1, cols, d1, d2, board, result, n);
            
            cols[col] = false;
            d1[id1] = false;
            d2[id2] = false;
        }
    }
}
