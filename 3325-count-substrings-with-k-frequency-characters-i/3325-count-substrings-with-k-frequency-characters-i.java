class Solution {
    public int numberOfSubstrings(String s, int k) {
        int l = 0;
        int r = 0;
        int count = 0;
        int[] arr = new int[26];
        while (r < s.length()) {
            arr[s.charAt(r) - 'a']++;
            while (arr[s.charAt(r) - 'a'] == k) {
                count = count + s.length() - r;
                arr[s.charAt(l) - 'a']--;
                l++;
            }
            r++;
        }
        return count;
    }
}