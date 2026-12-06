import java.util.ArrayList;
import java.util.List;

class Solution {
    public int findTheWinner(int n, int k) {
        List<Integer> friends = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            friends.add(i);
        }
        
        int currentIndex = 0;
        while (friends.size() > 1) {
            // Find the index of the friend who loses
            currentIndex = (currentIndex + k - 1) % friends.size();
            friends.remove(currentIndex);
        }
        
        return friends.get(0);
    }
}
