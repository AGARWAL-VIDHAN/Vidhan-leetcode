class Solution {
    public int[] getAverages(int[] nums, int k) {
        int[] avgs = new int[nums.length];
        long sum = 0;
        int l = 0;
        int r = 2 * k + 1;
        if (2 * k < nums.length) {
            for (int i = 0; i < 2 * k + 1; i++) {
                sum += nums[i];
            }
            avgs[k]=(int)(sum/(2*k+1));
        }
        for (int i = 0; i < nums.length; i++) {
            if (i - k < 0 || i + k >= nums.length) {
                avgs[i] = -1;
            } else {
                if(i==k){
                    continue;
                }
                sum -= nums[l];
                sum += nums[r];
                avgs[i]=(int)(sum/(2*k+1));
                l++;
                r++;
            }
        }
        return avgs;
    }
}