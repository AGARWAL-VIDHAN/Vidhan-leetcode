class Solution {
    public long subArrayRanges(int[] nums) {
        int r = 0;
        int l = 0;
        long sum = 0;
        long max = -1000000001;
        long min = 1000000001;
        while (r < nums.length && l < nums.length) {
            max = Math.max(max, nums[r]);
            min = Math.min(min, nums[r]);
            sum += max - min;
            r++;
            if (r == nums.length) {
                l++;
                r = l;
                max = -1000000001;
                min = 1000000001;
            }
        }
        return sum;
    }
}