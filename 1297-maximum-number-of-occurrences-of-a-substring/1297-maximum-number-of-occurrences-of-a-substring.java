class Solution {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
        HashMap<String, Integer> mpp = new HashMap<>();
        int max = 0;
        for (int i = 0; i < s.length() - minSize + 1; i++) {
            String curr = s.substring(i, i + minSize);
            if (isValid(curr, maxLetters)) {
                mpp.put(curr, mpp.getOrDefault(curr, 0) + 1);
                max = Math.max(max, mpp.get(curr));
            }
        }
        return max;
    }

    private boolean isValid(String curr, int maxLetters) {
        HashSet<Character> set = new HashSet<>();
        for (Character c : curr.toCharArray()) {
            set.add(c);
        }
        return set.size() <= maxLetters;
    }
}