class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> arr = new ArrayList<>();
        HashMap<Integer, Integer> mpp = new HashMap<>();
        Collections.sort(bulbs);
        for (int i = 0; i < bulbs.size(); i++) {
            mpp.put(bulbs.get(i), mpp.getOrDefault(bulbs.get(i), 0) + 1);
        }
        for (int i : mpp.keySet()) {
            if (mpp.get(i) % 2 != 0) {
                arr.add(i);
            }
        }
        Collections.sort(arr);
        return arr;
    }
}