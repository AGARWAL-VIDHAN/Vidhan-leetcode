class Solution {
    public long zeroFilledSubarray(int[] nums) {
        int r = 0;
        int count = 0;
        long ans = 0;
        while (r < nums.length) {
            if (nums[r] == 0) {
                ++count;
                ans+=count;
            }
            else{
                count=0;
            }
           
            r++;
        }
        return ans;
    }
}