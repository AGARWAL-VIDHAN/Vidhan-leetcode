class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        Arrays.sort(freq);
        int count = 0;
        int ans = 0;
        int l = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] == 0) {
                count++;
                l = i;
            } else if (26 - count > k) {

                ans += freq[i];
                count++;

            } else {
                if (ans > 0) {
                    return ans;
                }
                return 0;
            }
        }
        return ans;
    }
}