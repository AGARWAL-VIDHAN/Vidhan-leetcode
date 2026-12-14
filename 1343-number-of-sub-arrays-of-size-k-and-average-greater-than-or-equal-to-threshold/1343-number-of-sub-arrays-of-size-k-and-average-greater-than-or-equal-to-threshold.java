class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum = 0;
        int count = 0;
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }
        if (sum / k >= threshold) {
            count++;
        }
        int l = 0;
        int r = k;
        while (r < arr.length) {
            sum += arr[r];
            sum -= arr[l];
            if (sum / k >= threshold) {
                count++;
            }
            l++;
            r++;
        }
        return count;
    }
}