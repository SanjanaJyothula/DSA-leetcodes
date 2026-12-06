import java.util.Queue;
import java.util.LinkedList;

class Solution {
    public boolean canReach(int[] arr, int start) {
        int n = arr.length;
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        
        queue.offer(start);
        visited[start] = true;
        
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            
            // If we find an index with value 0, return true
            if (arr[curr] == 0) {
                return true;
            }
            
            // Possible next jump positions
            int[] nextIndices = {curr + arr[curr], curr - arr[curr]};
            
            for (int next : nextIndices) {
                // Check bounds and whether the index has been visited
                if (next >= 0 && next < n && !visited[next]) {
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }
        
        return false;
    }
}
