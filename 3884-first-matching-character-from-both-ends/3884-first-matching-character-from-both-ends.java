class Solution {
    public int firstMatchingIndex(String s) {
        int min = 101;
        for (int i = 0; i <= s.length() / 2; i++) {
            if (s.charAt(i) == s.charAt(s.length() - i - 1)) {
                min = Math.min(min, i);
            }
        }
        if (min == 101) {
            return -1;
        }
        return min;
    }
}