class Solution {
    public long getDescentPeriods(int[] prices) {
        int r = 0;
        long ans = 1;
        int count =1;
        int diff = 0;
        while (r + 1 < prices.length) {
            diff = prices[r] - prices[r + 1];
            if (diff != 1) {
                count=1;
                
            } else {
                ++count ;
            }
            ans+=count;
            r++;
        }
        return ans;
    }
}