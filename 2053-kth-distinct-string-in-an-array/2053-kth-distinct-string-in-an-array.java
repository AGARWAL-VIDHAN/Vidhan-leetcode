class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> mpp = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            mpp.put(arr[i], mpp.getOrDefault(arr[i], 0) + 1);
        }
        int a = 0;
        for (String s : arr) {
            if (mpp.get(s) == 1) {
                if (a == k - 1) {
                    return s;
                }
                a++;
            }
        }
        return "";
    }
}