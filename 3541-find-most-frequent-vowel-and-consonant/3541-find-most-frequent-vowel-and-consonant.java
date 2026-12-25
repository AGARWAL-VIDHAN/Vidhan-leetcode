class Solution {
    public int maxFreqSum(String s) {
        int vowelCount = 0;
        int constantCount = 0;
        HashMap<Character, Integer> mpp = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            mpp.put(s.charAt(i), mpp.getOrDefault(s.charAt(i), 0) + 1);
            if (s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o'
                    || s.charAt(i) == 'u') {
                vowelCount = Math.max(mpp.get(s.charAt(i)), vowelCount);
            } else {
                constantCount = Math.max(mpp.get(s.charAt(i)), constantCount);
            }
        }
        return vowelCount + constantCount;
    }
}