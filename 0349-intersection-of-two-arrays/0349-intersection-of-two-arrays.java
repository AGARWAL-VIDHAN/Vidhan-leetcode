class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        ArrayList<Integer> lst = new ArrayList<>();
        HashMap<Integer, Integer> mpp = new HashMap<>();
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        for (int i = 0; i < nums1.length; i++) {
            mpp.put(nums1[i], mpp.getOrDefault(nums1[i], 0) + 1);
        }
        for (int i = 0; i < nums2.length; i++) {
            if (mpp.getOrDefault(nums2[i], 0) > 0) {
                if (i == 0) {
                    lst.add(nums2[i]);
                } else if ((nums2[i] != nums2[i - 1])) {
                    lst.add(nums2[i]);
                }
            }
        }
        int[] result = new int[lst.size()];
        for (int i = 0; i < lst.size(); i++) {
            result[i] = lst.get(i);
        }
        return result;
    }
}