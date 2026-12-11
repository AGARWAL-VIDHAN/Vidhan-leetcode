class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double ans=0;
        double sum=0;
        int r=k;
        int l=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        ans=sum/k;
        while(r<nums.length){
           sum+=nums[r];
           sum-=nums[l];
           ans=Math.max(sum/k,ans);
           r++;
           l++;
        }
        return ans;
    }
}