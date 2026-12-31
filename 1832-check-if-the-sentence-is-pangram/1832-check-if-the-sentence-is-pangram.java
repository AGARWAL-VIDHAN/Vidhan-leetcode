class Solution {
    public boolean checkIfPangram(String sentence) {
        HashMap<Character, Integer> mpp = new HashMap<>();
        for (int i = 0; i < sentence.length(); i++) {
            mpp.put(sentence.charAt(i), mpp.getOrDefault(sentence.charAt(i), 0) + 1);
        }
        if (mpp.size() == 26) {
            return true;
        }
        return false;
    }
}