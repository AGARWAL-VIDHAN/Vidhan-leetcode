class Solution {
    public int maxDistinct(String s) {
        HashMap<Character, Integer> mpp = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            mpp.put(s.charAt(i), mpp.getOrDefault(s.charAt(i), 0) + 1);
        }
        return mpp.size();
    }
}