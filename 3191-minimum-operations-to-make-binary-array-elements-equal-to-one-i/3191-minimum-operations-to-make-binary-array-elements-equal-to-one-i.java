class Solution {
    public int minOperations(int[] nums) {
        int r = 0;
        int n = nums.length;
        int count = 0;
        while (r <= n - 3) {
            if (nums[r] == 0) {
                for (int i = r; i < r + 3; i++) {
                    if (nums[i] == 0) {
                        nums[i] = 1;
                    } else {
                        nums[i] = 0;
                    }
                }
                count++;
            }
            r++;
        }
        if (nums[n - 2] == 0 || nums[n - 1] == 0) {
            return -1;
        } else {
            return count;
        }
    }
}