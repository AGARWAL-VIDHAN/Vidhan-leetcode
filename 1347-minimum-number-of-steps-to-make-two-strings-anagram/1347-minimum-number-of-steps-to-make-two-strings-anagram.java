class Solution {
    public int minSteps(String s, String t) {
        HashMap<Character, Integer> mpp1 = new HashMap<>();
        HashMap<Character, Integer> mpp2 = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            mpp1.put(s.charAt(i), mpp1.getOrDefault(s.charAt(i), 0) + 1);
            mpp2.put(t.charAt(i), mpp2.getOrDefault(t.charAt(i), 0) + 1);
        }
        int ans = 0;
        for (Character ch : mpp1.keySet()) {
            if (mpp2.containsKey(ch)) {
                if (mpp2.get(ch) <= mpp1.get(ch)) {
                    ans += mpp1.get(ch) - mpp2.get(ch);
                }
            } else {
                ans += mpp1.get(ch);
            }
        }
        return ans;
    }
}