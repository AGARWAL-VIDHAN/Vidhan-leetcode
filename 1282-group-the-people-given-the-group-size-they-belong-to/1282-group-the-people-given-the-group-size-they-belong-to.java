class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] used = new boolean[groupSizes.length];
        for (int i = 0; i < groupSizes.length; i++) {
            if (used[i]) {
                continue;
            }
            List<Integer> list = new ArrayList<>();
            int target = groupSizes[i];
            for (int j = i; j < groupSizes.length && list.size() < target; j++) {
                if (groupSizes[j] == target) {
                    used[j] = true;
                    list.add(j);
                }
            }
            ans.add(list);
        }
        return ans;
    }
}