class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] diff = new int[n + 1];

        for (int[] shift : shifts) {
            int start = shift[0];
            int end = shift[1];
            int delta = (shift[2] == 1) ? 1 : -1;

            diff[start] += delta;
            diff[end + 1] -= delta;
        }

        char[] result = new char[n];
        int runningShift = 0;

        for (int i = 0; i < n; i++) {
            runningShift += diff[i];
            int netShift = ((runningShift % 26) + 26) % 26;
            result[i] = (char) ('a' + (s.charAt(i) - 'a' + netShift) % 26);
        }

        return new String(result);
    }
}
