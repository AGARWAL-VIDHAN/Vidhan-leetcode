class Solution {
    private int subArray(int[] nums, int k) {
        int l = 0;
        int r = 0;
        HashMap<Integer, Integer> mpp = new HashMap<>();
        int count = 0;
        while (r < nums.length) {
            mpp.put(nums[r], mpp.getOrDefault(nums[r], 0) + 1);
            while (mpp.size() > k) {
                mpp.put(nums[l], mpp.get(nums[l]) - 1);
                if (mpp.get(nums[l]) == 0) {
                    mpp.remove(nums[l]);
                }
                l++;
            }
            count += r - l + 1;
            r++;
        }
        return count;
    }

    public int subarraysWithKDistinct(int[] nums, int k) {
        return (subArray(nums, k) - subArray(nums, k - 1));
    }
}