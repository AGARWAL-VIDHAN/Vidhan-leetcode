class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int ans = 100001;
        int diff = 0;
        int r = k - 1;
        int l = 0;
        while (r < nums.length) {
            diff = nums[r] - nums[l];
            ans = Math.min(ans, diff);
            r++;
            l++;
        }
        return ans;
    }
}