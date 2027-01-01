class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> mpp1 = new HashMap<>();
        HashMap<Integer, Integer> mpp2 = new HashMap<>();
        int[] answer = new int[2];
        for (int i = 0; i < nums1.length; i++) {
            mpp1.put(nums1[i], mpp1.getOrDefault(nums1[i], 0) + 1);
        }
        for (int i = 0; i < nums2.length; i++) {
            mpp2.put(nums2[i], mpp2.getOrDefault(nums2[i], 0) + 1);
        }
        for (int i : mpp1.keySet()) {
            if (mpp2.containsKey(i)) {
                answer[0] += mpp1.get(i);
            }
        }
        for (int i : mpp2.keySet()) {
            if (mpp1.containsKey(i)) {
                answer[1] += mpp2.get(i);
            }
        }
        return answer;
    }
}