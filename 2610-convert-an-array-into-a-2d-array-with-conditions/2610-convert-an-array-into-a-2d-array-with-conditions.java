class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        HashMap<Integer, Integer> mpp = new HashMap<>();
        List<List<Integer>> lst = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            mpp.put(nums[i], mpp.getOrDefault(nums[i], 0) + 1);
        }
        while (!mpp.isEmpty()) {
            List<Integer> temp = new ArrayList<>();
            List<Integer> remove = new ArrayList<>();
            for (int i : mpp.keySet()) {
                temp.add(i);
                mpp.put(i, mpp.get(i) - 1);
                if (mpp.get(i) == 0) {
                    remove.add(i);
                }
            }
            for (int i : remove) {
                mpp.remove(i);
            }
            lst.add(temp);
        }
        return lst;
    }
}