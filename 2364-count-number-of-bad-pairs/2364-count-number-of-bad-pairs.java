class Solution {
    public long countBadPairs(int[] nums) {
        long count = 0;
        Map<Integer, Integer> diffcount = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int diff = i - nums[i];
            int goodCount = diffcount.getOrDefault(diff, 0);
            count += i - goodCount;
            diffcount.put(diff, goodCount + 1);
        }
        return count;
    }
}