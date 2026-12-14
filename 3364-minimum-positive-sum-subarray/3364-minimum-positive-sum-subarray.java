class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int p=0;
        int q=0;
        int sum=0;
        int ans=100000;
        for(int i=l;i<r+1;i++){
            p=0;
            sum=0;
            for(int j=0;j<i;j++){
                sum+=nums.get(j);
            }
            if(sum>0){
               ans=Math.min(sum,ans);
            }
            q=i;
            while(q<nums.size()){
                sum+=nums.get(q);
                sum-=nums.get(p);
                if(sum>0){
                    ans=Math.min(sum,ans);
                }
                q++;
                p++;
            }
        }
        if(ans==100000){
            return -1;
        }
        return ans;
    }
}