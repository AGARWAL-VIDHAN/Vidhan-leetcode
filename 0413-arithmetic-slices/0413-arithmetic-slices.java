class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int l = 0;
        int r = 0;
        int count = 0;
        if (nums.length < 3) {
            return 0;
        }
        while (r + 2 < nums.length) {
            while (r + 2 < nums.length && (nums[r] - nums[r + 1] != nums[r + 1] - nums[r + 2])) {
                r++;
                l = r;
            }
            if (r + 2 >= nums.length) {
                break;
            }
            count += r - l + 1;
            r++;
        }
        return count;
    }
}