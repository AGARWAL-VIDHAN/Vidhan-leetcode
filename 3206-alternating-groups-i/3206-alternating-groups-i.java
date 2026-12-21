class Solution {
    public int numberOfAlternatingGroups(int[] colors) {
        int count = 0;
        for (int i = 1; i <= colors.length; i++) {
            if (colors[i % colors.length] != colors[(i + 1) % colors.length]
                    && colors[i % colors.length] != colors[(i - 1) % colors.length]) {
                count++;
            }
        }
        return count;
    }
}