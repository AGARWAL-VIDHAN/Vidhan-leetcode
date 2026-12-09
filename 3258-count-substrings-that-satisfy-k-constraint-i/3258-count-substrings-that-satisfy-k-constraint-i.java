class Solution {
    public int countKConstraintSubstrings(String s, int k) {
        int l = 0;
        int r = 0;
        int count = 0;
        int count0 = 0;
        int count1 = 0;
        while (r < s.length()) {
            if (s.charAt(r) == '1') {
                count1++;
            } else {
                count0++;
            }
            while (!(count0 <=k) && !(count1 <= k)) {
                if (s.charAt(l) == '1') {
                    count1--;
                } else {
                    count0--;
                }
                l++;
            }
            count +=  r - l + 1;
            r++;
        }
        return count;
    }
}