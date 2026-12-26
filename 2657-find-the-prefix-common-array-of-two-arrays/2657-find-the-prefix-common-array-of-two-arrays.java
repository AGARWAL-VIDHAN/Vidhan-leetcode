class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        HashMap<Integer, Integer> mpp = new HashMap<>();
        int[] arr = new int[A.length];
        int ans = 0;
        for (int i = 0; i < A.length; i++) {
            mpp.put(A[i], mpp.getOrDefault(A[i], 0) + 1);
            mpp.put(B[i], mpp.getOrDefault(B[i], 0) + 1);
            if (mpp.get(A[i]) == 2 && mpp.get(B[i]) == 2) {
                ans++;
                if (A[i] != B[i]) {
                    ans++;
                }
            } else if (mpp.get(A[i]) == 2 || mpp.get(B[i]) == 2) {
                ans++;
            }
            arr[i] = ans;
        }
        return arr;
    }
}