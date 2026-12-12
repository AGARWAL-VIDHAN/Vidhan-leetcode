class Solution {
    public long maxProduct(int[] nums) {
        long arr[]= new long[nums.length];
        for(int i=0;i<nums.length;i++){
            arr[i]=Math.abs(nums[i]);
        }
        Arrays.sort(arr);
        return (arr[nums.length-1]*arr[nums.length-2]*100000);
    }
}