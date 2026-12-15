class Solution {
    public int longestSubarray(int[] nums) {
        int l=0;
        int r=0;
        int count=0;
        int len=0;
        while(r<nums.length){
            if(nums[r]!=1){
                count++;
            }
            if(count==2){
                while(count==2){
                     if(nums[l]==0){
                         count--;
                     }
                     l++;
                }  
            }
            len=Math.max(len,r-l);
            r++;
        }
        return len;
    }
}