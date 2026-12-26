class Solution {
    public int findPermutationDifference(String s, String t) {
        HashMap<Character, Integer> mpp1 = new HashMap<>();
        HashMap<Character, Integer> mpp2 = new HashMap<>();
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            mpp1.put(s.charAt(i), i);
            mpp2.put(t.charAt(i), i);
        }
        for (int i = 0; i < t.length(); i++) {
            sum += Math.abs(mpp1.get(s.charAt(i)) - mpp2.get(s.charAt(i)));
        }
        return sum;
    }
}