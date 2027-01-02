class Solution {
    public int minSteps(String s, String t) {
        int[] ans = new int[26];
        for (int i = 0; i < s.length(); i++) {
            ans[s.charAt(i) - 'a']++;
            ans[t.charAt(i) - 'a']--;
        }
        int steps = 0;
        for (int i : ans) {
            if (i > 0) {
                steps += i;
            }
        }
        return steps;
    }
}