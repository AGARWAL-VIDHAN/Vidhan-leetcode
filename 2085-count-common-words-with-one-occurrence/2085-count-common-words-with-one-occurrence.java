class Solution {
    public int countWords(String[] words1, String[] words2) {
        int count = 0;
        HashMap<String, Integer> mpp1 = new HashMap<>();
        HashMap<String, Integer> mpp2 = new HashMap<>();
        for (int i = 0; i < words1.length; i++) {
            mpp1.put(words1[i], mpp1.getOrDefault(words1[i], 0) + 1);
        }
        for (int i = 0; i < words2.length; i++) {
            mpp2.put(words2[i], mpp2.getOrDefault(words2[i], 0) + 1);
        }
        for (String s : words1) {
            if (mpp1.get(s) == mpp2.get(s) && mpp1.get(s) == 1) {
                count++;
            }
        }
        return count;
    }
}