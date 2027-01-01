class Solution {
    public String getHint(String secret, String guess) {
        HashMap<Character, Integer> mpp1 = new HashMap<>();
        HashMap<Character, Integer> mpp2 = new HashMap<>();
        int count1 = 0;
        int count2 = 0;
        for (int i = 0; i < secret.length(); i++) {
            if (secret.charAt(i) == guess.charAt(i)) {
                count1++;
            }
            mpp1.put(secret.charAt(i), mpp1.getOrDefault(secret.charAt(i), 0) + 1);
            mpp2.put(guess.charAt(i), mpp2.getOrDefault(guess.charAt(i), 0) + 1);
        }
        for (Character i : mpp1.keySet()) {
            if (mpp2.containsKey(i)) {
                if (mpp1.get(i) <= mpp2.get(i)) {
                    count2 += mpp1.get(i);
                } else {
                    count2 += mpp2.get(i);
                }
            }
        }
        count2 = count2 - count1;
        String str = String.valueOf(count1) + "A" + String.valueOf(count2) + "B";
        return str;
    }
}