class Solution {
    public int longestOnes(int[] nums, int k) {
        int r = 0;
        int l = 0;
        int count = 0;
        int maxlen = 0;
        while (l < nums.length) {
            if (nums[l] != 1) {
                count++;
            }
            if (count == k+1) {
                while (count == k+1) {
                    if (nums[r] == 0) {
                        count--;
                    }
                    r++;
                }
            }
            maxlen = Math.max(maxlen, l - r + 1);
            l++;
        }
        return maxlen;
    }
}