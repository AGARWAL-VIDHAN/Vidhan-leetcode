class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int len = nums.length;
        int l = 0;
        int r = 0;
        int sum = 0;
        while (r < nums.length) {
            sum += nums[r];
            while (sum >= target) {
                len = Math.min(len, r - l + 1);
                sum -= nums[l];
                l++;
            }
            r++;
        }
        if (len == nums.length && l == 0) {
            return 0;
        }
        return len;
    }
}